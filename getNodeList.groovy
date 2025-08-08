def call(String label) {
    def jenkins = Jenkins.getInstanceOrNull()
    if (jenkins == null) {
        error "Jenkins instance is not available."
    }

    def nodes = jenkins.nodes.findAll {
        it.toComputer()?.online && it.assignedLabels*.name.contains(label)
    }*.nodeName

    if (nodes.isEmpty()) {
        error "No online nodes found with label: ${label}"
    }

    return nodes
}

library 'f10-jenkins-library@1.1_patches'

node {
    withMaven(maven: 'maven 3.10', jdk: 'OpenJDK 21') {
        patchDocumentation {
            documentationProject 'linkki'
            mavenModule 'vaadin-flow/doc'
            mavenParameters '-PpatchDocumentation'
            legacyMode false
        }
    }
}
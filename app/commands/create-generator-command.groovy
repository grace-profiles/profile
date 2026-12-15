description('Creates a new generate-* Command for the profile') {
    usage '''grace create-generator-command [Command Name] [Target Dir] [Convention]

Example: grace create-generator-command Controller controllers'''
    argument name: 'Command Name', description: 'The name of the Command', required: true
    argument name: 'Target Directory', description: 'The target directory', required: true
    argument name: 'Convention', description: 'The convention to use for file names, defaults to command name', required: false
    flag name: 'force', type: 'boolean', description: 'Whether to overwrite existing files', required: false
}

if (args) {
    def scriptName = GrailsNameUtils.getClassNameForLowerCaseHyphenSeparatedName(args[0]) 
    def model = model(scriptName).asMap()

    model.put('targetDirectory', args[1])
    model.put('convention', args.size() == 3 ? args[2] : model.simpleName)    

    render template: 'commands/GeneratorCommand.groovy',
           destination: file("app/commands/generate-${model.lowerCaseName}.groovy"),
           model: model,
           overwrite: flag('force')

    render template: 'templates/GeneratorTemplate.groovy',
           destination: file("src/main/templates/${args[1]}/${model.simpleName}.groovy"),
           model: model,
           overwrite: flag('force')           
}
else {
    error 'No command name specified'
}

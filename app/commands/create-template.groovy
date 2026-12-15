description('Creates a new template for the profile') {
    usage 'grace create-template [Template Name]'
    argument name: 'Template Name', description: 'The name of the Template', required: true
    flag name: 'force', type: 'boolean', description: 'Whether to overwrite existing files', required: false
}

if (args) {
	def model = model(args[0])

    render template: 'templates/GeneratorTemplate.groovy',
		    destination: file("src/main/templates/${model.packagePath}/${model.simpleName}.groovy"),
		    model: model,
		    overwrite: flag('force')
}
else {
    error 'No template name specified'
}

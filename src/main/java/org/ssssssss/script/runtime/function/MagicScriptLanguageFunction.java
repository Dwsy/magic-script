package org.ssssssss.script.runtime.function;

import org.ssssssss.script.MagicResourceLoader;
import org.ssssssss.script.runtime.Variables;

import java.util.Map;
import java.util.function.BiFunction;

public class MagicScriptLanguageFunction implements MagicScriptLambdaFunction{

	private final BiFunction<Map<String, Object>, String, Object> function;

	private final String content;

	public MagicScriptLanguageFunction(String language, String content) {
		function = MagicResourceLoader.loadScriptLanguage(language);
		this.content = content;
	}

	@Override
	public Object apply(Variables variables, Object[] args) {
		Map<String, Object> vars = variables.getVariables();
		System.out.println(vars);
		return function.apply(vars, this.content);
	}
}

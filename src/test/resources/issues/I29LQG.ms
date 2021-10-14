// https://gitee.com/ssssssss-team/magic-api/issues/I29LQG
import 'org.ssssssss.script.MagicScriptContext' as context;
var test = (obj) => {
    System.out.println(obj);
    var x = '';
    return context.get().eval('obj.name') + context.get().eval('x');
}
return test({name : 'xxx'}) == 'xxx'
package org.intense.ast;

import org.intense.SymbolTable
import org.intense.Types.FunctionType
import org.intense.Types.Type

class DefNode(
    atom: AtomNode,
    returnType: ASTNode,
    defArguments: MutableList<DefArgumentNode>? = null,
    dataListNode: MutableList<ASTNode>,
) : ASTNode() {
    private var body: MutableList<ASTNode> = dataListNode
    private var name: AtomNode = atom
    private var dataType = returnType
    private var arguments:List<DefArgumentNode>? = defArguments

    override fun inferType(env: SymbolTable): Type {
        val argTypes = mutableListOf<Type>()
        if(arguments!=null&&arguments!!.isNotEmpty()) {
            for (it in arguments!!) {
                argTypes.add(it.inferType(env))
            }
        }
        return FunctionType(argTypes,dataType.inferType(env))
    }

    override fun toKotlinCode(env: SymbolTable): String {
        val code = StringBuilder()

        code.append("void " + name.value)
        if (arguments !=null && arguments?.isNotEmpty() == true) {
            val args: StringBuilder = StringBuilder()
            for (it in arguments?.indices!!) {
                args.append(arguments!![it].toKotlinCode(env))
                if (it < arguments!!.lastIndex) {
                    args.append(", ")
                }

            }
            //TODO dataType.toKotlinCode(env) need to implement based on dynamic calculation
            code.append("(${args})"  + "{\n\t")

        } else {
            // TODO + dataType.toKotlinCode(env)
            code.append("() "  + "{\n\t")
        }

        for (it in body) {
            code.append(it.toKotlinCode(env))
        }
        code.append("\n}")
        return code.toString()
    }
}

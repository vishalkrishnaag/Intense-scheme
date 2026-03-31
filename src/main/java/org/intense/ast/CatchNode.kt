package org.intense.ast;

import org.intense.SymbolTable
import org.intense.Types.IntType
import org.intense.Types.Type

class CatchNode(atom: AtomNode, dataListNode: DataListNode) : ASTNode() {
    private var body: DataListNode? = dataListNode
    private var name: AtomNode = atom

    override fun inferType(env: SymbolTable): Type {
        return IntType()
    }

    override fun toKotlinCode(env: SymbolTable): String {
            return "\ncatch  (" + name.value +  ") { " + body?.toKotlinCode(env) + "}\n"
    }
}

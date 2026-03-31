package org.intense.ast

import org.intense.SymbolTable
import org.intense.Types.NoneType
import org.intense.Types.Type

class DefArgumentNode(
    argAtom: AtomNode,
) : ASTNode() {
    /*
    * A single argument like a:Int 100 is captured here */
    private var atom: AtomNode = argAtom
    override fun inferType(env: SymbolTable): Type {
        return NoneType()
    }

    override fun toKotlinCode(env: SymbolTable): String {
        // TODO :${dataType.toKotlinCode(env) calculate types dynamically
        return "${atom.value}}"
    }
}
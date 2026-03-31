package org.intense;

import org.intense.ast.ASTNode
import java.io.File

class Compiler(private var environment: SymbolTable) {
    private fun formatCCode(codePath: String): Unit {
        val pb:ProcessBuilder = ProcessBuilder("clang-format", "-i", codePath);
        pb.inheritIO();
        val p:Process = pb.start();
        p.waitFor();
    }


    fun generateKotlinFile(astNodes: List<ASTNode>, outputPath: String) {
        val codeBuilder = StringBuilder()
        codeBuilder.appendLine("#include <stdio.h>");
        codeBuilder.appendLine("#include <string.h>");
        codeBuilder.appendLine("#include <stdlib.h>");
        for (node in astNodes) {
            println("evaluating $node")
            val code = node.toKotlinCode(environment)
            codeBuilder.appendLine(code)
        }

        File(outputPath).writeText(codeBuilder.toString())
        formatCCode(outputPath)
    }


}

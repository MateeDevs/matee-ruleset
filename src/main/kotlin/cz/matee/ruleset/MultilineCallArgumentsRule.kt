package cz.matee.ruleset

import com.intellij.lang.ASTNode
import org.jetbrains.kotlin.psi.KtValueArgumentList

internal class MultilineCallArgumentsRule : LayoutRule("multiline-call-arguments") {
    override fun beforeVisitChildNodes(node: ASTNode) {
        val arguments = node.psi as? KtValueArgumentList ?: return
        if (arguments.arguments.size >= 2 && arguments.arguments.any { it.isNamed() }) {
            wrapArguments(
                arguments,
            )
        }
    }
}

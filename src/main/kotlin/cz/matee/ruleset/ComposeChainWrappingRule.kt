package cz.matee.ruleset

import com.intellij.lang.ASTNode
import org.jetbrains.kotlin.psi.KtQualifiedExpression

internal class ComposeChainWrappingRule : LayoutRule("compose-chain-wrapping") {
    override fun beforeVisitChildNodes(node: ASTNode) {
        val expression = node.psi as? KtQualifiedExpression ?: return
        if (!expression.isInComposeFunction()) {
            return
        }
        val chain = expression.callChain() ?: return
        if (chain.isModifier || chain.callCount < 2) {
            return
        }
        wrapChainCalls(
            node,
            chain.calls,
        )
    }
}

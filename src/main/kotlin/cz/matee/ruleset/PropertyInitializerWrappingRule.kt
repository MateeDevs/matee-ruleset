package cz.matee.ruleset

import com.intellij.lang.ASTNode
import com.intellij.psi.PsiWhiteSpace
import org.jetbrains.kotlin.psi.KtBinaryExpression
import org.jetbrains.kotlin.psi.KtCallExpression
import org.jetbrains.kotlin.psi.KtProperty

internal class PropertyInitializerWrappingRule : LayoutRule("property-initializer-wrapping") {
    override fun afterVisitChildNodes(node: ASTNode) {
        val property = node.psi as? KtProperty ?: return
        val initializer = property.initializer ?: return
        if (initializer !is KtCallExpression && initializer !is KtBinaryExpression) {
            return
        }
        val gap = initializer.node.treePrev ?: return
        val equals = gap.treePrev ?: return
        if (gap.psi is PsiWhiteSpace && '\n' in gap.text && equals.text == "=" &&
            fitsOnLine(
                equals,
                "= ${initializer.text.lineSequence().first()}",
                replacedEndOffset = initializer.textRange.startOffset + initializer.text.lineSequence().first().length,
            )
        ) {
            whitespaceBefore(
                initializer.node,
                " ",
                "Keep the initializer receiver beside '=' when it fits",
            )
        }
    }
}

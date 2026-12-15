package cz.matee.ruleset

import com.intellij.lang.ASTNode
import com.intellij.psi.PsiComment
import com.intellij.psi.PsiElement
import com.intellij.psi.util.PsiTreeUtil

internal fun ASTNode.lineIndent(): String =
    psi.containingFile.text
        .substring(
            0,
            startOffset,
        )
        .substringAfterLast('\n')
        .takeWhile { it == ' ' || it == '\t' }

internal fun PsiElement.hasComments(): Boolean =
    PsiTreeUtil.findChildOfType(
        this,
        PsiComment::class.java,
    ) != null

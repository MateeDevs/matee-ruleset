package cz.matee.ruleset

import io.github.ktlint.core.cli.ruleset.core.api.RuleSetV2Provider
import io.github.ktlint.core.rule.engine.core.api.RuleSetId
import io.github.ktlint.core.rule.engine.core.api.RuleV2Provider

class MateeRuleSetProvider : RuleSetV2Provider(RuleSetId("matee")) {
    override fun getRuleProviders(): Set<RuleV2Provider> =
        setOf(
            RuleV2Provider { MultilineCallArgumentsRule() },
            RuleV2Provider { ArgumentValueWrappingRule() },
            RuleV2Provider { PropertyInitializerWrappingRule() },
            RuleV2Provider { ComparisonWrappingRule() },
            RuleV2Provider { IfConditionWrappingRule() },
            RuleV2Provider { WhenBranchWrappingRule() },
            RuleV2Provider { ComposeSingleArgumentCallRule() },
            RuleV2Provider { ComposeChainWrappingRule() },
            RuleV2Provider { ComposeModifierChainWrappingRule() },
            RuleV2Provider { ComposeUiSpacingRule() },
            RuleV2Provider { ComposeModifierArgumentOrderRule() },
        )
}

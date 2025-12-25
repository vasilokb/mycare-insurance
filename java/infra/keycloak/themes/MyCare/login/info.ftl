<#import "template.ftl" as layout>
<@layout.registrationLayout displayMessage=false; section>
    <#if section = "header">
        <#if messageHeader??>
            ${msg("updateAction")}
        <#else>
            <#if requiredActions?? && requiredActions?size != 0 && requiredActions[0] == "UPDATE_PASSWORD">
                ${msg("updateAction")}
            <#else>
                ${message.summary}
            </#if>
        </#if>
    <#elseif section = "form">
      <div id="kc-info-message">
        <p class="instruction">
            <#if requiredActions??>
                ${msg("updateAction")}
                <#list requiredActions>:
                <b><#items as reqActionItem>${kcSanitize(msg("requiredAction.${reqActionItem}"))?no_esc}<#sep>, </#items></b>
                </#list>
            <#else>
                ${msg("success")}
            </#if>
        </p>
          <#if skipLink??>
          <#else>

              <#if pageRedirectUri?has_content>
                <p><a href="${pageRedirectUri}">${kcSanitize(msg("backToApplication"))?no_esc}</a>
                </p>
              <#elseif actionUri?has_content>
                <p><a href="${actionUri}">${kcSanitize(msg("proceedWithAction"))?no_esc}</a></p>
              <#elseif (client.baseUrl)?has_content>
                <p><a href="${client.baseUrl}">${kcSanitize(msg("backToApplication"))?no_esc}</a>
                </p>
              </#if>
          </#if>
      </div>
    </#if>
</@layout.registrationLayout>
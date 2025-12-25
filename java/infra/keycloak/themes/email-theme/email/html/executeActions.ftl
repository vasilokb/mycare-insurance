<#import "template.ftl" as layout>
<@layout.emailLayout>
  <p>Вы запросили обновление аккаунта:</p>
  <ul>
      <#if requiredActions?seq_contains("UPDATE_PASSWORD")>
        <li>Установка нового пароля</li>
      </#if>
  </ul>
  <a href="${link}">Перейти к обновлению</a>
  <p>Ссылка истечёт через ${linkExpiration}.</p>
  <hr/>
  <p>Игнорируйте ссылку, если не запрашивали действие</p>
</@layout.emailLayout>
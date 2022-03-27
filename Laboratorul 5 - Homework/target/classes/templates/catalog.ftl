<#if name??>
   The name of the catalog is ${name}.
<#else>
   The catalog doesn't have a name.
</#if>

<#if items??>
   List of products:

 <#list items as item>
     Item id: ${item.id}
     title: ${item.title}
     <#if item.author??>
     author: ${item.author}
     </#if>
     <#if item.year??>
     year: ${item.year}
     </#if>
     <#if item.location??>
     location: ${item.location}
     </#if>

 </#list>
    <#else>
        The catalog doesn't have items.
</#if>
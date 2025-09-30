Feature: Testes completos no site DemoQA

  Scenario: Executar todos os fluxos com navegador aberto
    Given Acessa o site DemoQA
    When Clica em Forms e depois em Practice Form
    And Preenche o formulário com dados aleatórios
    Then Submete o formulário e fecha o popup

    When Clica em Alerts, Frame & Windows e depois Browser Windows
    And Clica no botão New Window e valida a nova janela

    When Clica em Elements e depois Web Tables
    And Cria, edita e deleta um registro
    And Cria 12 novos registros de forma dinâmica
    And Deleta todos os registros criados

    When Clica em Widgets e depois Progress Bar
    And Manipula a progress bar
	
	When Clica em Interactions e depois Sortable
    And Ordena os elementos em ordem crescente

    Then Fecha o navegador
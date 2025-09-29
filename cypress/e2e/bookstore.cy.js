describe('Desafio QA - API', () => {
  const baseUrlAccount = 'https://demoqa.com/Account/v1';
  const baseUrlBookStore = 'https://demoqa.com/BookStore/v1';
  
  const user = {
    userName: `user${Date.now()}`,
    password: 'Senha123!'
  };

  let userID;
  let token;
  let selectedBooks = [];

  it('Cria usuário', () => {
    cy.request('POST', `${baseUrlAccount}/User`, user)
      .then((res) => {
        expect(res.status).to.eq(201);
        userID = res.body.userID;
        cy.log('UserID:', userID);
      });
  });

  it('Gera token de acesso', () => {
    cy.request('POST', `${baseUrlAccount}/GenerateToken`, user)
      .then((res) => {
        expect(res.status).to.eq(200);
        token = res.body.token;
        cy.log('Token:', token);
      });
  });

  it('Confirma usuário autorizado', () => {
    cy.request({
      method: 'POST',
      url: `${baseUrlAccount}/Authorized`,
      headers: { Authorization: `Bearer ${token}` },
      body: user
    }).then((res) => {
      expect(res.status).to.eq(200);
      expect(res.body).to.be.true;
    });
  });

  it('Lista livros disponíveis', () => {
    cy.request(`${baseUrlBookStore}/Books`).then((res) => {
      expect(res.status).to.eq(200);
      expect(res.body.books).to.have.length.greaterThan(1);
      // Seleciona os dois primeiros livros
      selectedBooks = [
        { isbn: res.body.books[0].isbn },
        { isbn: res.body.books[1].isbn }
      ];
      cy.log('Livros selecionados:', JSON.stringify(selectedBooks));
    });
  });

  it('Reserva dois livros', () => {
    cy.request({
      method: 'POST',
      url: `${baseUrlBookStore}/Books`,
      headers: { Authorization: `Bearer ${token}` },
      body: {
        userId: userID,
        collectionOfIsbns: selectedBooks
      }
    }).then((res) => {
      expect(res.status).to.eq(201);
      cy.log('Livros reservados com sucesso');
    });
  });

  it('Lista detalhes do usuário com livros', () => {
    cy.request({
      method: 'GET',
      url: `${baseUrlAccount}/User/${userID}`,
      headers: { Authorization: `Bearer ${token}` }
    }).then((res) => {
      expect(res.status).to.eq(200);
      expect(res.body.books).to.have.length(2);
      cy.log('Detalhes do usuário:', JSON.stringify(res.body));
    });
  });
});

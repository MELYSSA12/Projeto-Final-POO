public void cadastrarCamiseta(Camiseta camiseta) {
    // Onde aparecem as interrogações (?) devemos substituir pelo prapareStatement
    String sql = "INSERT INTO Camisetas (tamanho, cor, corte, quantidade) VALUES (?, ?, ?, ?)";


    Connection conn = null;
    PreparedStatement pstm = null;


    try {
        //Conectar ao banco ConcectarBanco e chamar o metodo conectar
        conn = ConectarBanco.conectar();


        //Preparar a conexão para receber o comando SQL
        pstm = conn.prepareStatement(sql);


        // Substituir os (?) pelos valores reais recebidos nos parâmetros
        pstm.setString(1, camiseta.getTamanho());       // Substitui o 1º '?' pelo tamanho
        pstm.setString(2, camiseta.getCor());      // Substitui o 2º '?' pela cor
        pstm.setString(3, camiseta.getCorte());   // Substitui o 3º '?' pelo corte
        pstm.setInt(4, camiseta.getQuantidade()); //SUbstitui o 4º '?' pela quantidade
        // 5. Executar o comando no banco
        pstm.execute();


        System.out.println("Produto salvo com sucesso!");


    } catch (SQLException e) {
        System.out.println("Erro ao salvar: " + e.getMessage());
    } finally {
        // 6. Fechar as conexões (Boa prática essencial!)
        try {
            if (pstm != null) pstm.close();
            if (conn != null) conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}


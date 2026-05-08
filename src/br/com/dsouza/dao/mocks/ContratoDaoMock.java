package br.com.dsouza.dao.mocks;

import br.com.dsouza.dao.IContratoDao;

public class ContratoDaoMock implements IContratoDao {
    @Override
    public void salvar() {
    }

    @Override
    public String buscar() {
        return "Sucesso";
    }

    @Override
    public String excluir() {
        return "Sucesso";
    }

    @Override
    public String atualizar() {
        return "Sucesso";
    }
}

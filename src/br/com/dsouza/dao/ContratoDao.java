package br.com.dsouza.dao;

public class ContratoDao implements IContratoDao{

    @Override
    public void salvar() {
        throw new UnsupportedOperationException("Sem banco");
    }

    @Override
    public String buscar() {
        throw new UnsupportedOperationException("Sem banco");
    }

    @Override
    public String excluir() {
        throw new UnsupportedOperationException("Sem banco");
    }

    @Override
    public String atualizar() {
        throw new UnsupportedOperationException("Sem banco");
    }
}

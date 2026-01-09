document.addEventListener('DOMContentLoaded', () => {
    const alunosLista = document.getElementById('alunos-lista');
    const nomeAlunoInput = document.getElementById('nome-aluno');
    const notasAlunoInput = document.getElementById('notas-aluno');
    const adicionarAlunoBtn = document.getElementById('adicionar-aluno');

    const fetchAlunos = async () => {
        const response = await fetch('/api/alunos');
        const alunos = await response.json();
        alunosLista.innerHTML = '';
        alunos.forEach(aluno => {
            const alunoDiv = document.createElement('div');
            alunoDiv.classList.add('aluno');
            alunoDiv.innerHTML = `
                <strong>${aluno.nome}</strong> - Notas: ${aluno.notas.join(', ')}
            `;
            alunosLista.appendChild(alunoDiv);
        });
    };

    const adicionarAluno = async () => {
        const nome = nomeAlunoInput.value;
        const notas = notasAlunoInput.value.split(',').map(n => parseFloat(n.trim()));
        if (nome && notas.length > 0) {
            await fetch('/api/alunos', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify({ nome, notas })
            });
            nomeAlunoInput.value = '';
            notasAlunoInput.value = '';
            fetchAlunos();
        }
    };

    adicionarAlunoBtn.addEventListener('click', adicionarAluno);
    fetchAlunos();
});

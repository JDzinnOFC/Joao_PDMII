package com.example.projetopdmii;

import android.app.AlertDialog;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuizFragment extends Fragment {

    private TextView txtAcertos;
    private TextView txtErros;
    private TextView txtPerguntaContador;
    private ProgressBar progressBarQuiz;
    private TextView txtPorcentagem;
    private TextView txtPerguntaText;
    private TextView txtFeedbackQuiz;

    private RadioGroup radioGroupOpcoes;
    private RadioButton radioOpcaoA;
    private RadioButton radioOpcaoB;
    private RadioButton radioOpcaoC;
    private RadioButton radioOpcaoD;

    private Button btnVerificarQuiz;
    private Button btnProximoQuiz;

    private List<Pergunta> listaPerguntas;
    private int indicePerguntaAtual = 0;
    private int acertos = 0;
    private int erros = 0;
    private int opcaoSelecionada = -1; // 0=A, 1=B, 2=C, 3=D
    private boolean respostaVerificada = false;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_quiz, container, false);

        // Header drawer button
        view.findViewById(R.id.btnMenuDrawerQuiz).setOnClickListener(v -> {
            if (getActivity() instanceof Tela02) {
                ((Tela02) getActivity()).openDrawer();
            }
        });

        // Initialize UI components
        txtAcertos = view.findViewById(R.id.txtAcertos);
        txtErros = view.findViewById(R.id.txtErros);
        txtPerguntaContador = view.findViewById(R.id.txtPerguntaContador);
        progressBarQuiz = view.findViewById(R.id.progressBarQuiz);
        txtPorcentagem = view.findViewById(R.id.txtPorcentagem);
        txtPerguntaText = view.findViewById(R.id.txtPerguntaText);
        txtFeedbackQuiz = view.findViewById(R.id.txtFeedbackQuiz);

        radioGroupOpcoes = view.findViewById(R.id.radioGroupOpcoes);
        radioOpcaoA = view.findViewById(R.id.radioOpcaoA);
        radioOpcaoB = view.findViewById(R.id.radioOpcaoB);
        radioOpcaoC = view.findViewById(R.id.radioOpcaoC);
        radioOpcaoD = view.findViewById(R.id.radioOpcaoD);

        btnVerificarQuiz = view.findViewById(R.id.btnVerificarQuiz);
        btnProximoQuiz = view.findViewById(R.id.btnProximoQuiz);

        // Load music questions
        carregarListaPerguntas();

        // Option selection listener
        radioGroupOpcoes.setOnCheckedChangeListener((group, checkedId) -> {
            if (respostaVerificada) return; // Ignore if already verified

            resetarBackgroundOpcoes();

            if (checkedId == R.id.radioOpcaoA) {
                opcaoSelecionada = 0;
                radioOpcaoA.setBackgroundResource(R.drawable.bg_option_selected_dark);
            } else if (checkedId == R.id.radioOpcaoB) {
                opcaoSelecionada = 1;
                radioOpcaoB.setBackgroundResource(R.drawable.bg_option_selected_dark);
            } else if (checkedId == R.id.radioOpcaoC) {
                opcaoSelecionada = 2;
                radioOpcaoC.setBackgroundResource(R.drawable.bg_option_selected_dark);
            } else if (checkedId == R.id.radioOpcaoD) {
                opcaoSelecionada = 3;
                radioOpcaoD.setBackgroundResource(R.drawable.bg_option_selected_dark);
            }
        });

        // Button Verificar
        btnVerificarQuiz.setOnClickListener(v -> verificarResposta());

        // Button Próximo
        btnProximoQuiz.setOnClickListener(v -> proximaPergunta());

        // Display first question
        exibirPerguntaAtual();

        return view;
    }

    private void carregarListaPerguntas() {
        listaPerguntas = new ArrayList<>();

        listaPerguntas.add(new Pergunta(
                "Quem é o artista da faixa 'Adulto Ideal' presente na Mixtape do aplicativo?",
                "Derek", "Alee", "Ryu, The Runner", "Matuê", "C"
        ));

        listaPerguntas.add(new Pergunta(
                "Em que cidade nos Estados Unidos o gênero Trap teve suas origens nos anos 2000?",
                "New York", "Los Angeles", "Atlanta", "Chicago", "C"
        ));

        listaPerguntas.add(new Pergunta(
                "Qual é o elemento de bateria/grave marcante que define o som característico do Trap?",
                "Bumbo de Jazz", "Caixa de Bossa Nova", "Prato de Metal", "Grave 808", "D"
        ));

        listaPerguntas.add(new Pergunta(
                "Qual destas faixas de Ryu, The Runner está disponível no player da Mixtape?",
                "Kenny G", "Essa é a Vida de um Corredor", "Vampiro", "Anos 70", "B"
        ));

        listaPerguntas.add(new Pergunta(
                "Qual artista canta a faixa 'Essa é a Vida de um Gangsta 2' na Mixtape do app?",
                "Alee", "Ryu, The Runner", "Derek", "Veigh", "C"
        ));

        listaPerguntas.add(new Pergunta(
                "Qual artista é o responsável pela música 'Party' que está na playlist da Mixtape?",
                "Ryu, The Runner", "Derek", "T.I.", "Alee", "D"
        ));

        listaPerguntas.add(new Pergunta(
                "O que caracteriza o ritmo rápido dos hi-hats (pratos) nas batidas de Trap?",
                "Subdivisão em triplos (triplet flow)", "Ritmo de Samba", "Batida 4/4 sem variação", "Valsa ternária", "A"
        ));

        listaPerguntas.add(new Pergunta(
                "Qual recurso vocal é amplamente utilizado pelos artistas de Trap para criar melodias marcantes?",
                "Canto Operístico", "Vocal Growl", "Autotune", "Beatbox", "C"
        ));

        listaPerguntas.add(new Pergunta(
                "Quantas faixas no total estão disponíveis no player da Mixtape Trap do aplicativo?",
                "3 faixas", "5 faixas", "10 faixas", "12 faixas", "B"
        ));

        listaPerguntas.add(new Pergunta(
                "Qual é o nome da versão estendida do álbum de Ryu, The Runner presente no player?",
                "Trap Brasil", "Corredor Vol. 1", "Mixtape Gold", "EVDC Deluxe", "D"
        ));

        listaPerguntas.add(new Pergunta(
                "Na estética e cultura do Trap, qual estilo de vestuário é fortemente associado aos artistas?",
                "Traje Esporte Fino", "Streetwear", "Roupas Épicas", "Uniformes Tradicionais", "B"
        ));

        listaPerguntas.add(new Pergunta(
                "Qual pioneiro americano do Trap lançou o histórico álbum 'Trap Muzik' em 2003?",
                "T.I.", "Eminem", "Snoop Dogg", "Kanye West", "A"
        ));

        listaPerguntas.add(new Pergunta(
                "No player do aplicativo, qual botão é usado para alternar entre reproduzir e pausar a música?",
                "SeekBar", "Botão Próxima", "Botão central Play/Pause", "Botão Voltar", "C"
        ));

        listaPerguntas.add(new Pergunta(
                "Qual elemento visual do player exibe a imagem correspondente à música em reprodução?",
                "SeekBar", "TextView do Tempo", "Menu Drawer", "ImageView da Capa da Música", "D"
        ));

        listaPerguntas.add(new Pergunta(
                "Qual das opções abaixo descreve a temática frequente das músicas de Trap?",
                "Poesia barroca do século XVIII", "Superação, vivências urbanas e conquistas", "História medieval", "Contos de fadas", "B"
        ));

        listaPerguntas.add(new Pergunta(
                "Qual produtor americano é amplamente conhecido na produção de batidas marcantes de Trap?",
                "Metro Boomin", "Mozart", "Beethoven", "Bob Marley", "A"
        ));

        listaPerguntas.add(new Pergunta(
                "Qual controle na tela do player permite avançar ou retroceder a posição da música?",
                "Button", "TextView", "SeekBar", "ImageView", "C"
        ));

        listaPerguntas.add(new Pergunta(
                "O termo 'Trap' originalmente se referia a quais locais nas cidades americanas?",
                "Estúdios de gravação de luxo", "Teatros de ópera", "Praias de Miami", "Locais e pontos periféricos das cidades", "D"
        ));

        listaPerguntas.add(new Pergunta(
                "Qual tela do aplicativo contém o guia interativo em slides sobre a história do Trap?",
                "Guia Cultural Trap (Tela03)", "Tela Quiz", "Tela Login", "Tela Inicial", "A"
        ));

        listaPerguntas.add(new Pergunta(
                "O que acontece quando o usuário clica em uma música da playlist na tela do player?",
                "O aplicativo fecha", "Inicia a reprodução da faixa com sua capa", "O Quiz é reiniciado", "O celular vibra", "B"
        ));

        for (Pergunta p : listaPerguntas) {
            p.embaralharOpcoes();
        }
        Collections.shuffle(listaPerguntas);
    }

    private void exibirPerguntaAtual() {
        if (indicePerguntaAtual >= listaPerguntas.size()) return;

        Pergunta p = listaPerguntas.get(indicePerguntaAtual);

        // Update labels and progress
        int total = listaPerguntas.size();
        int numeroAtual = indicePerguntaAtual + 1;
        int progresso = (numeroAtual * 100) / total;

        txtAcertos.setText("Acertos: " + acertos);
        txtErros.setText("Erros: " + erros);
        txtPerguntaContador.setText("Pergunta " + numeroAtual + "/" + total);
        progressBarQuiz.setProgress(progresso);
        txtPorcentagem.setText(progresso + "%");

        // Set Question and Options
        txtPerguntaText.setText(p.getPergunta());
        radioOpcaoA.setText(p.getOpcaoA());
        radioOpcaoB.setText(p.getOpcaoB());
        radioOpcaoC.setText(p.getOpcaoC());
        radioOpcaoD.setText(p.getOpcaoD());

        // Reset state
        radioGroupOpcoes.clearCheck();
        resetarBackgroundOpcoes();
        txtFeedbackQuiz.setVisibility(View.GONE);
        opcaoSelecionada = -1;
        respostaVerificada = false;
        habilitarOpcoes(true);
    }

    private void resetarBackgroundOpcoes() {
        radioOpcaoA.setBackgroundResource(R.drawable.bg_option_default_dark);
        radioOpcaoB.setBackgroundResource(R.drawable.bg_option_default_dark);
        radioOpcaoC.setBackgroundResource(R.drawable.bg_option_default_dark);
        radioOpcaoD.setBackgroundResource(R.drawable.bg_option_default_dark);
    }

    private void habilitarOpcoes(boolean habilitar) {
        radioOpcaoA.setEnabled(habilitar);
        radioOpcaoB.setEnabled(habilitar);
        radioOpcaoC.setEnabled(habilitar);
        radioOpcaoD.setEnabled(habilitar);
    }

    private int converterGabaritoParaIndex(String gabarito) {
        if (gabarito == null) return 0;
        switch (gabarito.trim().toUpperCase()) {
            case "A":
            case "0":
                return 0;
            case "B":
            case "1":
                return 1;
            case "C":
            case "2":
                return 2;
            case "D":
            case "3":
                return 3;
            default:
                return 0;
        }
    }

    private void verificarResposta() {
        if (opcaoSelecionada == -1) {
            Toast.makeText(getContext(), "Por favor, selecione uma opção!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (respostaVerificada) {
            Toast.makeText(getContext(), "Você já verificou esta pergunta! Clique em Próximo.", Toast.LENGTH_SHORT).show();
            return;
        }

        Pergunta p = listaPerguntas.get(indicePerguntaAtual);
        int indexGabarito = converterGabaritoParaIndex(p.getGabarito());

        respostaVerificada = true;
        habilitarOpcoes(false);

        RadioButton radioSelecionado = getRadioButtonPorIndex(opcaoSelecionada);
        RadioButton radioGabarito = getRadioButtonPorIndex(indexGabarito);

        if (opcaoSelecionada == indexGabarito) {
            // Correct answer
            acertos++;
            if (radioSelecionado != null) {
                radioSelecionado.setBackgroundResource(R.drawable.bg_option_correct_dark);
            }
            txtFeedbackQuiz.setText("✓ Resposta Correta!");
            txtFeedbackQuiz.setTextColor(Color.parseColor("#34D399"));
            txtFeedbackQuiz.setVisibility(View.VISIBLE);
        } else {
            // Wrong answer
            erros++;
            if (radioSelecionado != null) {
                radioSelecionado.setBackgroundResource(R.drawable.bg_option_wrong_dark);
            }
            if (radioGabarito != null) {
                radioGabarito.setBackgroundResource(R.drawable.bg_option_correct_dark);
            }
            txtFeedbackQuiz.setText("✕ Resposta Incorreta! Gabarito: " + p.getGabarito());
            txtFeedbackQuiz.setTextColor(Color.parseColor("#F87171"));
            txtFeedbackQuiz.setVisibility(View.VISIBLE);
        }

        txtAcertos.setText("Acertos: " + acertos);
        txtErros.setText("Erros: " + erros);
    }

    private RadioButton getRadioButtonPorIndex(int index) {
        switch (index) {
            case 0: return radioOpcaoA;
            case 1: return radioOpcaoB;
            case 2: return radioOpcaoC;
            case 3: return radioOpcaoD;
            default: return null;
        }
    }

    private void proximaPergunta() {
        if (!respostaVerificada) {
            Toast.makeText(getContext(), "Por favor, clique em Verificar antes de ir para a próxima!", Toast.LENGTH_SHORT).show();
            return;
        }

        indicePerguntaAtual++;

        if (indicePerguntaAtual < listaPerguntas.size()) {
            exibirPerguntaAtual();
        } else {
            mostrarResultadoFinal();
        }
    }

    private void mostrarResultadoFinal() {
        int total = listaPerguntas.size();
        int porcentagemFinal = (acertos * 100) / total;

        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle("🎉 Quiz da Mixtape Concluído!");
        builder.setMessage("Você respondeu todas as " + total + " perguntas sobre Trap!\n\n" +
                "✓ Acertos: " + acertos + "\n" +
                "✕ Erros: " + erros + "\n" +
                "📊 Desempenho: " + porcentagemFinal + "%");

        builder.setPositiveButton("Reiniciar Quiz", (dialog, which) -> {
            indicePerguntaAtual = 0;
            acertos = 0;
            erros = 0;
            carregarListaPerguntas();
            exibirPerguntaAtual();
        });

        builder.setNegativeButton("Tela Inicial", (dialog, which) -> {
            if (getActivity() instanceof Tela02) {
                ((Tela02) getActivity()).navegarPara(R.id.nav_home);
            }
        });

        builder.setCancelable(false);
        builder.show();
    }
}
package com.example.projetopdmii;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.Locale;

public class MixtapeFragment extends Fragment {

    private MediaPlayer mediaPlayer;
    private Handler handler;
    private Runnable updateSeekBarRunnable;

    private SeekBar seekBar;
    private TextView textoMusica;
    private TextView tempoAtual;
    private TextView tempoRestante;

    private ImageView anterior;
    private ImageView proxima;
    private ImageView playPause;
    private ImageView stop;
    private ImageView imgCapaMusica;

    private Button btnTela03;

    private int musicaAtual = 0;

    private int[] musicas = {
            R.raw.m1,
            R.raw.m2,
            R.raw.m3,
            R.raw.m4,
            R.raw.m5
    };

    private int[] capas = {
            R.drawable.img1,
            R.drawable.img2,
            R.drawable.img3,
            R.drawable.img4,
            R.drawable.img5
    };

    private String[] nomes = {
            "Adulto Ideal - Ryu, The Runner",
            "Essa é a Vida de um Corredor - Ryu, The Runner",
            "EVDC Deluxe - Ryu, The Runner",
            "Essa é a Vida de um Gangsta 2 - Derek",
            "Party - Alee"
    };

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_mixtape, container, false);

        handler = new Handler();

        view.findViewById(R.id.btnMenuDrawerMixtape).setOnClickListener(v -> {
            if (getActivity() instanceof Tela02) {
                ((Tela02) getActivity()).openDrawer();
            }
        });

        seekBar = view.findViewById(R.id.seekBar);
        textoMusica = view.findViewById(R.id.textView);
        tempoAtual = view.findViewById(R.id.textView3);
        tempoRestante = view.findViewById(R.id.textView4);

        anterior = view.findViewById(R.id.imageView);
        proxima = view.findViewById(R.id.imageView2);
        playPause = view.findViewById(R.id.imgPlayPause);
        stop = view.findViewById(R.id.imgStop);
        imgCapaMusica = view.findViewById(R.id.imgCapaMusica);
        btnTela03 = view.findViewById(R.id.btnTela03);

        view.findViewById(R.id.card1).setOnClickListener(v -> selecionarMusica(0));
        view.findViewById(R.id.card2).setOnClickListener(v -> selecionarMusica(1));
        view.findViewById(R.id.card3).setOnClickListener(v -> selecionarMusica(2));
        view.findViewById(R.id.card4).setOnClickListener(v -> selecionarMusica(3));
        view.findViewById(R.id.card5).setOnClickListener(v -> selecionarMusica(4));

        playPause.setOnClickListener(v -> alternarPlayPause());
        stop.setOnClickListener(v -> pararMusica());

        anterior.setOnClickListener(v -> {
            musicaAtual = (musicaAtual - 1 + musicas.length) % musicas.length;
            selecionarMusica(musicaAtual);
        });

        proxima.setOnClickListener(v -> {
            musicaAtual = (musicaAtual + 1) % musicas.length;
            selecionarMusica(musicaAtual);
        });

        btnTela03.setOnClickListener(v -> {
            pararMusica();
            Intent intent = new Intent(getActivity(), Tela03.class);
            startActivity(intent);
        });

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser && mediaPlayer != null) {
                    mediaPlayer.seekTo(progress);
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        atualizarInterfaceMusica();

        return view;
    }

    private void selecionarMusica(int index) {
        pararMusica();
        musicaAtual = index;
        atualizarInterfaceMusica();
        iniciarMusica();
    }

    private void alternarPlayPause() {
        if (mediaPlayer == null) {
            iniciarMusica();
        } else if (mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
            playPause.setImageResource(R.drawable.play_circle_48px);
        } else {
            mediaPlayer.start();
            playPause.setImageResource(R.drawable.pause_circle_48px);
            iniciarSeekBarUpdate();
        }
    }

    private void iniciarMusica() {
        pararMusica();

        mediaPlayer = MediaPlayer.create(getContext(), musicas[musicaAtual]);
        if (mediaPlayer == null) return;

        seekBar.setMax(mediaPlayer.getDuration());
        mediaPlayer.start();
        playPause.setImageResource(R.drawable.pause_circle_48px);

        mediaPlayer.setOnCompletionListener(mp -> {
            playPause.setImageResource(R.drawable.play_circle_48px);
            pararMusica();
        });

        iniciarSeekBarUpdate();
    }

    private void iniciarSeekBarUpdate() {
        if (updateSeekBarRunnable == null) {
            updateSeekBarRunnable = new Runnable() {
                @Override
                public void run() {
                    if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                        int pos = mediaPlayer.getCurrentPosition();
                        int dur = mediaPlayer.getDuration();

                        seekBar.setProgress(pos);
                        tempoAtual.setText(formatarTempo(pos));
                        tempoRestante.setText(formatarTempo(dur - pos));

                        handler.postDelayed(this, 500);
                    }
                }
            };
        }
        handler.post(updateSeekBarRunnable);
    }

    private void pararMusica() {
        if (handler != null && updateSeekBarRunnable != null) {
            handler.removeCallbacks(updateSeekBarRunnable);
        }

        if (mediaPlayer != null) {
            try {
                if (mediaPlayer.isPlaying()) {
                    mediaPlayer.stop();
                }
            } catch (Exception ignored) {}
            try {
                mediaPlayer.release();
            } catch (Exception ignored) {}
            mediaPlayer = null;
        }

        playPause.setImageResource(R.drawable.play_circle_48px);
        seekBar.setProgress(0);
        tempoAtual.setText("00:00");
        tempoRestante.setText("00:00");
    }

    private void atualizarInterfaceMusica() {
        textoMusica.setText(nomes[musicaAtual]);
        imgCapaMusica.setImageResource(capas[musicaAtual]);
    }

    private String formatarTempo(int millis) {
        int segundos = (millis / 1000) % 60;
        int minutos = (millis / (1000 * 60)) % 60;
        return String.format(Locale.getDefault(), "%02d:%02d", minutos, segundos);
    }

    @Override
    public void onPause() {
        super.onPause();
        pararMusica();
    }

    @Override
    public void onDestroyView() {
        pararMusica();
        super.onDestroyView();
    }
}
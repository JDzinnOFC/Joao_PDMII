package com.example.projetopdmii;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import java.util.ArrayList;

public class Tela03 extends AppCompatActivity {

    private ViewPager2 viewPager;
    private ArrayList<Slide> lista;

    private Button btnVoltar;
    private ImageView imgSom;
    private TextView textoConteudo;

    private MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_tela03);

        viewPager = findViewById(R.id.viewpager);
        btnVoltar = findViewById(R.id.btnVoltar);
        imgSom = findViewById(R.id.imgSom);
        textoConteudo = findViewById(R.id.textoFilosofia);

        lista = new ArrayList<>();

        lista.add(new Slide(
                "O que é Trap?",
                R.drawable.img1,
                "O Trap é um subgênero do hip-hop que surgiu nos anos 2000 no sul dos Estados Unidos e conquistou o mundo inteiro.\n\nO estilo é conhecido pelos seus graves pesados de 808, hi-hats rápidos e acelerados, sintetizadores sombrios e atmosferas marcantes. A palavra 'trap' originalmente se referia a locais nas cidades americanas, mas transformou-se em um movimento cultural global.\n\nNo Brasil, o Trap se consolidou como um dos gêneros mais ouvidos da música urbana, refletindo a realidade, o estilo de vida e a estética das ruas."
        ));

        lista.add(new Slide(
                "De onde veio?",
                R.drawable.img2,
                "Originado em Atlanta, Georgia, o Trap foi moldado por produtores e rappers que trouxeram sonoridades eletrônicas e ritmos intensos para o rap tradicional.\n\nNomes pioneiros nos EUA como T.I., Young Jeezy e Gucci Mane abriram caminho, enquanto produtores inovaram na criação das batidas marcantes.\n\nAo chegar ao Brasil, o gênero ganhou uma identidade única, mesclando influências locais, gírias próprias e produções de altíssimo nível que dominam as plataformas digitais."
        ));

        lista.add(new Slide(
                "Como soa?",
                R.drawable.img3,
                "A sonoridade do Trap é inconfundível. Os graves profundos (sub-bass) vibrando em frequências baixas são a espinha dorsal de qualquer faixa.\n\nOs hi-hats acelerados em triplos (triplet flow) criam um ritmo dinâmico, enquanto os vocais frequentemente utilizam autotune como um instrumento expressivo para transmitir melodia e atitude.\n\nO resultado é uma música envolvente, cheia de energia, que se destaca tanto em fones de ouvido quanto em grandes caixas de som."
        ));

        lista.add(new Slide(
                "Letras e vivência",
                R.drawable.img4,
                "As letras de Trap abordam temas como superação, conquistas, ostentação, relacionamentos, moda e a correria do dia a dia.\n\nArtistas como Ryu, The Runner, Derek e Alee trazem em suas faixas relatos de suas trajetórias, ambições e o estilo de vida 'gangsta' e 'corredor'.\n\nExiste uma forte conexão entre a lírica e a autenticidade do artista, permitindo que os ouvintes se identifiquem com as histórias de esforço e sucesso."
        ));

        lista.add(new Slide(
                "A estética",
                R.drawable.img5,
                "A estética do Trap vai muito além da música. Ela envolve moda streetwear, correntes, grillz, balaclavas, sneakers exclusivos e artes visuais marcantes.\n\nAs capas de álbuns e os videoclipes usam iluminações contrastantes, elementos futuristas ou urbanos, transmitindo uma atmosfera única e de atitude.\n\nÉ um movimento que une som, estilo e cultura visual em uma identidade forte que influencia a juventude no mundo inteiro."
        ));

        SlideAdapter adapter = new SlideAdapter(lista);

        viewPager.setAdapter(adapter);

        textoConteudo.setText(
                lista.get(0).getTexto()
        );

        viewPager.registerOnPageChangeCallback(
                new ViewPager2.OnPageChangeCallback() {

                    @Override
                    public void onPageSelected(int position) {

                        super.onPageSelected(position);

                        textoConteudo.setText(
                                lista.get(position).getTexto()
                        );
                    }
                }
        );

        imgSom.setOnClickListener(v -> {

            if (mediaPlayer == null) {

                mediaPlayer = MediaPlayer.create(
                        Tela03.this,
                        R.raw.m1
                );

                if (mediaPlayer == null) {
                    return;
                }

                mediaPlayer.setOnCompletionListener(mp -> {

                    imgSom.setImageResource(
                            R.drawable.play_circle_48px
                    );

                    pararMusica();
                });

                mediaPlayer.start();

                imgSom.setImageResource(
                        R.drawable.pause_circle_48px
                );

            } else if (mediaPlayer.isPlaying()) {

                mediaPlayer.pause();

                imgSom.setImageResource(
                        R.drawable.play_circle_48px
                );

            } else {

                mediaPlayer.start();

                imgSom.setImageResource(
                        R.drawable.pause_circle_48px
                );
            }
        });

        btnVoltar.setOnClickListener(v -> {

            pararMusica();

            Intent intent = new Intent(
                    Tela03.this,
                    Tela02.class
            );

            startActivity(intent);

            finish();
        });
    }

    private void pararMusica() {

        if (mediaPlayer != null) {

            try {

                if (mediaPlayer.isPlaying()) {
                    mediaPlayer.stop();
                }

            } catch (Exception ignored) {
            }

            try {
                mediaPlayer.release();
            } catch (Exception ignored) {
            }

            mediaPlayer = null;
        }

        if (imgSom != null) {

            imgSom.setImageResource(
                    R.drawable.play_circle_48px
            );
        }
    }

    @Override
    protected void onPause() {

        super.onPause();

        pararMusica();
    }

    @Override
    protected void onDestroy() {

        pararMusica();

        super.onDestroy();
    }
}
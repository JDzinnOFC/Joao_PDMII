package com.example.projetopdmii;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class HomeFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        view.findViewById(R.id.btnMenuDrawerHome).setOnClickListener(v -> {
            if (getActivity() instanceof Tela02) {
                ((Tela02) getActivity()).openDrawer();
            }
        });

        View.OnClickListener startQuizListener = v -> {
            if (getActivity() instanceof Tela02) {
                ((Tela02) getActivity()).navegarPara(R.id.nav_quiz);
            }
        };

        view.findViewById(R.id.cardHomeQuiz).setOnClickListener(startQuizListener);
        view.findViewById(R.id.btnHomeStartQuiz).setOnClickListener(startQuizListener);

        View.OnClickListener openMixtapeListener = v -> {
            if (getActivity() instanceof Tela02) {
                ((Tela02) getActivity()).navegarPara(R.id.nav_mixtape);
            }
        };

        view.findViewById(R.id.cardHomeMixtape).setOnClickListener(openMixtapeListener);
        view.findViewById(R.id.btnHomeOpenMixtape).setOnClickListener(openMixtapeListener);

        View.OnClickListener openSobreListener = v -> {
            if (getActivity() instanceof Tela02) {
                ((Tela02) getActivity()).navegarPara(R.id.nav_sobre);
            }
        };

        view.findViewById(R.id.cardHomeSobre).setOnClickListener(openSobreListener);
        view.findViewById(R.id.btnHomeOpenSobre).setOnClickListener(openSobreListener);

        return view;
    }
}
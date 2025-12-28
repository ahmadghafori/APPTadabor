package ir.app.tadabor.ui.vitrin;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.google.android.exoplayer2.ui.PlayerView;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

import ir.app.tadabor.R;

public class StoryModalFragment extends BottomSheetDialogFragment
{

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState)
    {
        View view = inflater.inflate(R.layout.layout_story_modal, container, false);

        //PlayerView playerView = view.findViewById(R.id.modal_player_view);
        // میتونی اینجا پلیر رو آماده کنی و ویدیو لود کنی

        //Button closeButton = view.findViewById(R.id.close_button);
        //closeButton.setOnClickListener(v -> dismiss());

        return view;
    }
}


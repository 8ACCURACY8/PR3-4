package com.example.pr3;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.pr3.databinding.FragmentTaskDetailBinding;
import com.example.pr3.models.TasksViewModel;


public class TaskDetailFragment extends Fragment {
    FragmentTaskDetailBinding binding;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentTaskDetailBinding.inflate(getLayoutInflater(),
                container,
                false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.floatingActionButton2.setOnClickListener(v -> {
            Navigation.findNavController(view).navigate(R.id.action_taskListFragment_to_addTaskFragment);
        });
    }

    public class ItemInfoFragment extends Fragment {

        private TasksViewModel viewModel;

        @Override
        public View onCreateView(LayoutInflater inflater, ViewGroup container,
                                 Bundle savedInstanceState) {

            viewModel = new ViewModelProvider(getActivity())
                    .get(TasksViewModel.class);
            return binding.getRoot();
        }
    }
}
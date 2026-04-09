package com.example.pr3;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.pr3.databinding.FragmentTaskListBinding;
import com.example.pr3.models.TasksViewModel;

public class TaskListFragment extends Fragment {

    private FragmentTaskListBinding binding;
    private TasksViewModel viewModel;
    private TasksListAdapter listAdapter;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentTaskListBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);


        viewModel = new ViewModelProvider(requireActivity()).get(TasksViewModel.class);


        listAdapter = new TasksListAdapter(viewModel.getTasks());
        binding.tasksList.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.tasksList.setAdapter(listAdapter);


        binding.floatingActionButton1.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.action_taskListFragment_to_addTaskFragment);
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
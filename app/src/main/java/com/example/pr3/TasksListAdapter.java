package com.example.pr3;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;
import com.example.pr3.databinding.TaskLayoutBinding;
import com.example.pr3.models.Task;
import java.util.List;

public class TasksListAdapter extends RecyclerView.Adapter<TasksListAdapter.TaskViewHolder> {

    private final List<Task> tasks;

    public TasksListAdapter(List<Task> tasks) {
        this.tasks = tasks;
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new TaskViewHolder(
                TaskLayoutBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        );
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int pos) {
        Task task = tasks.get(pos);
        holder.setTask(task);

        holder.itemView.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.action_taskListFragment_to_taskDetailFragment);
        });
    }

    @Override
    public int getItemCount() {
        return tasks.size();
    }

    public static class TaskViewHolder extends RecyclerView.ViewHolder {
        private final TaskLayoutBinding binding;

        public TaskViewHolder(TaskLayoutBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void setTask(Task task) {
            binding.cbDone.setText(task.getTitle());
            binding.cbDone.setChecked(task.isCompleted());
        }
    }
}
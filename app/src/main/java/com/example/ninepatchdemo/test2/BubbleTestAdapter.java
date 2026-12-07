package com.example.ninepatchdemo.test2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ninepatchdemo.R;
import com.example.ninepatchdemo.ninepatch.glide.BubbleNinePatchGlide;

import java.util.ArrayList;
import java.util.List;

/**
 * 展示带远程 .9 气泡背景的测试消息，并通过稳定消息 ID 测试列表复用。
 */
public class BubbleTestAdapter extends RecyclerView.Adapter<BubbleTestAdapter.BubbleViewHolder> {

    /**
     * 20 条独立测试消息，每条消息的标识在滚动重绑时保持不变。
     */
    private final List<TestMessage> messages = new ArrayList<>();

    /**
     * 所有测试消息共用的远程气泡 URL。
     */
    private final String bubbleUrl;

    /**
     * 初始化 20 条不同长度的消息，便于观察气泡拉伸和列表滚动。
     */
    public BubbleTestAdapter(String bubbleUrl) {
        this.bubbleUrl = bubbleUrl; // 所有消息共用同一份磁盘源文件缓存键
        for (int i = 1; i <= 20; i++) {
            String text = "第 " + i + " 条测试消息"; // 每条消息有不同的展示内容
            if (i % 3 == 0)
                text += "：这是一条较长的消息，用于观察聊天气泡在多行文字下的拉伸效果。"; // 测试多行内容
            else if (i % 3 == 1)
                text += "：你好！"; // 测试较短内容
            else
                text += "：测试列表滚动和气泡缓存。"; // 测试中等长度内容
            messages.add(new TestMessage("demo-list-message-" + i, text)); // 消息 ID 不随 ViewHolder 复用而变化
        }
    }

    /**
     * 创建显示气泡文字的列表项。
     */
    @NonNull
    @Override
    public BubbleViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_test2_bubble, parent, false); // 使用独立的气泡列表项布局
        return new BubbleViewHolder(view);
    }

    /**
     * 将当前消息和对应的 Glide 气泡请求绑定到列表项。
     */
    @Override
    public void onBindViewHolder(@NonNull BubbleViewHolder holder, int position) {
        TestMessage message = messages.get(position); // 根据数据而非 ViewHolder 保存消息标识
        holder.textView.setText(message.text); // 先绑定文字，避免复用时显示旧内容
        BubbleNinePatchGlide.load(holder.textView, bubbleUrl, message.id, BubbleNinePatchGlide.ChatArea.NORMAL); // 同一条消息重绑时使用同一个内存标识
    }

    /**
     * ViewHolder 被回收时解除气泡请求，允许 Glide 缓存不再使用的资源。
     */
    @Override
    public void onViewRecycled(@NonNull BubbleViewHolder holder) {
        BubbleNinePatchGlide.clear(holder.textView); // 结束当前 View 对气泡 Drawable 的引用
        super.onViewRecycled(holder);
    }

    /**
     * 返回测试列表的数据数量。
     */
    @Override
    public int getItemCount() {
        return messages.size();
    }

    /**
     * 持有一条气泡消息所需的文字控件。
     */
    static class BubbleViewHolder extends RecyclerView.ViewHolder {

        /**
         * 展示消息并承载 .9 气泡背景的控件。
         */
        final TextView textView;

        /**
         * 绑定列表项中的文字控件。
         */
        BubbleViewHolder(@NonNull View itemView) {
            super(itemView);
            textView = itemView.findViewById(R.id.tv_bubble_message); // 保存气泡背景目标 View
        }
    }

    /**
     * 保存一条测试消息及其稳定的内存资源标识。
     */
    private static class TestMessage {

        /**
         * 每条消息对应的稳定标识。
         */
        final String id;

        /**
         * 列表项展示的消息内容。
         */
        final String text;

        /**
         * 创建一条独立的测试消息。
         */
        TestMessage(String id, String text) {
            this.id = id; // 保存与 View 无关的消息标识
            this.text = text; // 保存测试文字
        }
    }
}

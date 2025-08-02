package com.example.live1;
import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import com.google.firebase.FirebaseApp;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ChildEventListener;
import java.util.ArrayList;
import java.util.List;

import android.text.TextUtils;
public class MainActivity extends AppCompatActivity {

    private RecyclerView chatRecyclerView;
    private MessageAdapter messageAdapter;
    private List<Message> messageList;
    private DatabaseReference chatRef;
    private String nickname; // Переменная для хранения прозвища
    private EditText nicknameInput; // Поле для ввода прозвища
    private Button nicknameButton; // Кнопка подтверждения прозвища

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Инициализация Firebase
        FirebaseApp.initializeApp(this);

        // Инициализация компонентов интерфейса
        chatRecyclerView = findViewById(R.id.chatListView);
        EditText messageInput = findViewById(R.id.messageInput);
        Button sendButton = findViewById(R.id.sendButton);
        nicknameInput = findViewById(R.id.nicknameInput);
        nicknameButton = findViewById(R.id.nicknameButton);

        // Настройка RecyclerView
        messageList = new ArrayList<>();
        messageAdapter = new MessageAdapter(messageList);
        chatRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        chatRecyclerView.setAdapter(messageAdapter);

        // Получение ссылки на базу данных
        chatRef = FirebaseDatabase.getInstance().getReference("chatRoom");

        // Загрузка сохраненного прозвища
        loadNickname();

        // Обработчик нажатия кнопки подтверждения прозвища
        nicknameButton.setOnClickListener(v -> {
            nickname = nicknameInput.getText().toString();
            if (!TextUtils.isEmpty(nickname)) {
                saveNickname(nickname); // Сохранение прозвища
                nicknameInput.setVisibility(View.GONE);
                nicknameButton.setVisibility(View.GONE);
                messageInput.setVisibility(View.VISIBLE);
                sendButton.setVisibility(View.VISIBLE);
            }
        });

        // Обработчик нажатия кнопки отправки сообщения
        sendButton.setOnClickListener(v -> {
            String messageContent = messageInput.getText().toString();
            if (!TextUtils.isEmpty(messageContent) && nickname != null) {
                Message message = new Message(nickname, messageContent);
                chatRef.push().setValue(message);
                messageInput.setText(""); // Очистка поля ввода
            }
        });

        // Слушатель для добавления новых сообщений
        chatRef.addChildEventListener(new ChildEventListener() {
            @Override
            public void onChildAdded(@NonNull DataSnapshot dataSnapshot, @Nullable String s) {
                Message message = dataSnapshot.getValue(Message.class);
                if (message != null) {
                    messageList.add(message);
                    messageAdapter.notifyItemInserted(messageList.size() - 1);
                    chatRecyclerView.scrollToPosition(messageList.size() - 1);
                    // Прокрутка вниз
                }
            }

            @Override
            public void onChildChanged(@NonNull DataSnapshot dataSnapshot, @Nullable String s) {}

            @Override
            public void onChildRemoved(@NonNull DataSnapshot dataSnapshot) {}

            @Override
            public void onChildMoved(@NonNull DataSnapshot dataSnapshot, @Nullable String s) {}

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {}
        });
    }

    private void loadNickname() {
        SharedPreferences sharedPreferences = getSharedPreferences("ChatPrefs", MODE_PRIVATE);
        nickname = sharedPreferences.getString("nickname", null);

        if (nickname != null) {
            nicknameInput.setVisibility(View.GONE);
            nicknameButton.setVisibility(View.GONE);
            findViewById(R.id.messageInput).setVisibility(View.VISIBLE);
            findViewById(R.id.sendButton).setVisibility(View.VISIBLE);
        }
    }

    private void saveNickname(String nickname) {
        SharedPreferences sharedPreferences = getSharedPreferences("ChatPrefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("nickname", nickname);
        editor.apply();
    }
}

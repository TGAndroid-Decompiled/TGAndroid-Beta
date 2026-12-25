package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_appendTodoList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class yp1 implements wx8, yp3 {
    public final boolean a;
    public final int b;
    public final Object c;
    public final Object d;

    public yp1(wx1 wx1Var, boolean z, qh7 qh7Var, int i) {
        this.c = wx1Var;
        this.a = z;
        this.d = qh7Var;
        this.b = i;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final void a(TLRPC.MessageMedia messageMedia) {
        int i;
        wx1 wx1Var = (wx1) this.c;
        qh7 qh7Var = (qh7) this.d;
        if (this.a) {
            TLMethod_messages_appendTodoList tLMethod_messages_appendTodoList = new TLMethod_messages_appendTodoList();
            tLMethod_messages_appendTodoList.peer = wx1Var.getMessagesController().n1(qh7.E0(qh7Var.k));
            tLMethod_messages_appendTodoList.msg_id = qh7Var.i1();
            if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    i = this.b;
                    if (i2 >= i) {
                        break;
                    }
                    i3 = Math.max(i3, tL_messageMediaToDo.todo.list.get(i2).id);
                    i2++;
                }
                while (i < tL_messageMediaToDo.todo.list.size()) {
                    TLRPC.TodoItem todoItem = tL_messageMediaToDo.todo.list.get(i);
                    if (todoItem.id <= i3) {
                        todoItem.id = i3 + 1;
                    }
                    tLMethod_messages_appendTodoList.list.add(todoItem);
                    i3 = Math.max(i3, todoItem.id);
                    i++;
                }
                TLRPC.MessageMedia messageMedia2 = qh7Var.k.media;
                if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                    tL_messageMediaToDo.completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
                }
            }
            qh7Var.k.media = messageMedia;
            wx1Var.getConnectionsManager().sendRequest(tLMethod_messages_appendTodoList, null);
            return;
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia3 = qh7Var.k.media;
            if (messageMedia3 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia3).completions;
            }
        }
        qh7Var.k.media = messageMedia;
        wx1Var.getSendMessagesHelper().s(qh7Var, null, null, null, null, null, null, null, false, false, null);
    }

    @Override
    public final boolean t(eq3 eq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, gjc gjcVar) {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        String str = (String) this.d;
        String str2 = LaunchActivity.I1;
        long j = ((ps7) arrayList.get(0)).a;
        Bundle bundle = new Bundle();
        bundle.putBoolean("scrollToTopOnResume", true);
        bundle.putBoolean("hasUrl", this.a);
        if (im3.B(j)) {
            bundle.putInt("enc_id", (int) (4294967295L & j));
        } else if (im3.D(j)) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        int i3 = this.b;
        if (!cq7.w1(i3).C(bundle, eq3Var, null, null)) {
            return true;
        }
        v28.f(i3).k(v28.s, new Object[0]);
        i57.e0(i3).V1(j, 0L, str, null, null, null, null, 0L, false, false, null);
        dx5 O = launchActivity.O();
        ((ActionBarLayout) O).U(new wx1(bundle), true, false);
        return true;
    }

    @Override
    public final boolean v(eq3 eq3Var) {
        return false;
    }

    public yp1(LaunchActivity launchActivity, boolean z, int i, String str) {
        this.c = launchActivity;
        this.a = z;
        this.b = i;
        this.d = str;
    }
}

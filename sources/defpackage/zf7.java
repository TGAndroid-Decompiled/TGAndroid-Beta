package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
public final class zf7 extends z71 {
    public final zg7 e;

    public zf7(zg7 zg7Var) {
        this.e = zg7Var;
    }

    @Override
    public final boolean b(Object obj) {
        Integer num = (Integer) obj;
        return true;
    }

    @Override
    public final void e(int i, Object obj, jic jicVar) {
        Integer num = (Integer) obj;
        this.e.getMessagesStorage().a.c(new vf7(i, (f) jicVar, (byte) 1));
    }

    @Override
    public final void f(int i, Object obj, long j, y71 y71Var) {
        Integer num = (Integer) obj;
        TLRPC.TL_messages_getAvailableEffects tL_messages_getAvailableEffects = new TLRPC.TL_messages_getAvailableEffects();
        tL_messages_getAvailableEffects.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_messages_getAvailableEffects, new wf7(y71Var, (byte) 1));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        pj7.a0(i).a.c(new en3(i, (TLRPC.messages_AvailableEffects) obj2, (byte) 27));
    }

    @Override
    public final void h(int i, long j) {
        SharedPreferences.Editor edit = this.e.Y3.edit();
        edit.putLong("effects_last_" + i, j).apply();
    }
}

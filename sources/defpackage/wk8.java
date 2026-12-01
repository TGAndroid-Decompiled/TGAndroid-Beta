package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.TreeMap;
public final class wk8 implements Handler.Callback {
    public final u07 a;
    public final sed b;
    public f73 f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final TreeMap e = new TreeMap();
    public final Handler d = mhc.q(this);
    public final pr c = new pr((byte) 1);

    public wk8(f73 f73Var, sed sedVar, u07 u07Var) {
        this.f = f73Var;
        this.b = sedVar;
        this.a = u07Var;
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (!this.r) {
            if (message.what != 1) {
                return false;
            }
            uk8 uk8Var = (uk8) message.obj;
            long j = uk8Var.a;
            long j2 = uk8Var.b;
            Long valueOf = Long.valueOf(j2);
            TreeMap treeMap = this.e;
            Long l = (Long) treeMap.get(valueOf);
            if (l == null) {
                treeMap.put(Long.valueOf(j2), Long.valueOf(j));
                return true;
            } else if (l.longValue() > j) {
                treeMap.put(Long.valueOf(j2), Long.valueOf(j));
            }
        }
        return true;
    }
}

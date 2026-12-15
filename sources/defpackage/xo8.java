package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.TreeMap;
public final class xo8 implements Handler.Callback {
    public final s37 a;
    public final vv9 b;
    public u83 f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final TreeMap e = new TreeMap();
    public final Handler d = gmc.q(this);
    public final qs c = new qs((byte) 1);

    public xo8(u83 u83Var, vv9 vv9Var, s37 s37Var) {
        this.f = u83Var;
        this.b = vv9Var;
        this.a = s37Var;
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (!this.r) {
            if (message.what != 1) {
                return false;
            }
            vo8 vo8Var = (vo8) message.obj;
            long j = vo8Var.a;
            long j2 = vo8Var.b;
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

package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class zd9 {
    public final int a;
    public final p5c b;
    public final int c;
    public final byte[] d;
    public final qy8 e;
    public final d8f f;
    public String g;
    public boolean h;
    public boolean i;
    public final ArrayList j = new ArrayList();

    public zd9(int i, p5c p5cVar, int i2, byte[] bArr, qy8 qy8Var, d8f d8fVar) {
        this.a = i;
        this.b = p5cVar;
        this.c = i2;
        this.d = bArr;
        this.e = qy8Var;
        this.f = d8fVar;
    }

    public final void a() {
        int i;
        if (!this.h && !this.i) {
            this.i = true;
            ?? tLMethod = new TLMethod();
            String str = this.g;
            if (str != null) {
                i = 10;
            } else {
                i = 15;
            }
            tLMethod.limit = i;
            tLMethod.peer = this.b;
            tLMethod.id = this.c;
            tLMethod.option = this.d;
            tLMethod.offset = str;
            ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod, new lc((byte) 0), new ud9(this, (byte) 1));
        }
    }
}

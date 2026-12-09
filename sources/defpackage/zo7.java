package defpackage;

import java.io.FileInputStream;
import java.nio.channels.FileLock;
public final class zo7 extends hz2 {
    public xp7 a;
    public FileInputStream b;
    public FileLock c;
    public boolean d;
    public Object e;
    public final ap7 f;
    public int h;

    public zo7(ap7 ap7Var, gz2 gz2Var) {
        super(gz2Var);
        this.f = ap7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.e(null, this);
    }
}

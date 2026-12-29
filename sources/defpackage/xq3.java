package defpackage;

import android.os.Process;
import android.text.style.ClickableSpan;
import android.view.View;
import java.util.LinkedList;
import org.telegram.ui.LocalTranslate.LocalTranslate;
public final class xq3 implements Runnable {
    public final byte a;

    public xq3(w86 w86Var) {
        this.a = (byte) 20;
    }

    private final void d() {
        LinkedList linkedList;
        boolean z;
        fi6 fi6Var;
        String str;
        int i = LocalTranslate.a;
        try {
            Process.setThreadPriority(9);
        } catch (Exception e) {
            ug4.g(e, true);
        }
        while (true) {
            synchronized (LocalTranslate.b) {
                while (true) {
                    linkedList = LocalTranslate.b;
                    boolean isEmpty = linkedList.isEmpty();
                    z = LocalTranslate.g;
                    if (!isEmpty) {
                        break;
                    }
                    if (z) {
                        LocalTranslate.e();
                        LocalTranslate.g = false;
                    }
                    try {
                        linkedList.wait(30000L);
                    } catch (InterruptedException unused) {
                    }
                    if (LocalTranslate.b.isEmpty()) {
                        LocalTranslate.e();
                    }
                }
                if (z) {
                    LocalTranslate.e();
                    LocalTranslate.g = false;
                }
                fi6Var = (fi6) linkedList.removeFirst();
            }
            if (!fi6Var.f) {
                try {
                    str = LocalTranslate.k(fi6Var);
                } catch (Throwable th) {
                    ug4.e("LocalTranslate: translation failed", th);
                    str = null;
                }
                if (!fi6Var.f) {
                    nm.h3(new ai6(fi6Var, str, (byte) 1));
                }
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xq3.run():void");
    }

    public xq3(byte b) {
        this.a = b;
    }

    public xq3(View view, pd6 pd6Var, ClickableSpan clickableSpan, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }
}

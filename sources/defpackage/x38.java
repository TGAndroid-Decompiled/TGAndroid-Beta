package defpackage;

import android.graphics.Path;
import java.util.ArrayList;
public final class x38 {
    private Path a = new Path();
    public float b = -1.0f;
    public final ArrayList c = new ArrayList();

    public final void a(String str, float f) {
        try {
            ?? obj = new Object();
            obj.a = new ArrayList();
            obj.b = f * 1.0f;
            String[] split = str.split(" ");
            int i = 0;
            while (i < split.length) {
                char charAt = split[i].charAt(0);
                if (charAt != 'C') {
                    if (charAt != 'L') {
                        if (charAt == 'M') {
                            ?? obj2 = new Object();
                            obj2.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                            i += 2;
                            obj2.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                            obj.a.add(obj2);
                        }
                    } else {
                        ?? obj3 = new Object();
                        obj3.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                        i += 2;
                        obj3.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                        obj.a.add(obj3);
                    }
                } else {
                    ?? obj4 = new Object();
                    obj4.c = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    obj4.d = (Float.parseFloat(split[i + 2]) - 28.0f) * 0.293f;
                    obj4.e = (Float.parseFloat(split[i + 3]) - 26.0f) * 0.293f;
                    obj4.f = (Float.parseFloat(split[i + 4]) - 28.0f) * 0.293f;
                    obj4.a = (Float.parseFloat(split[i + 5]) - 26.0f) * 0.293f;
                    i += 6;
                    obj4.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    obj.a.add(obj4);
                }
                i++;
            }
            this.c.add(obj);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void b(android.graphics.Canvas r20, android.graphics.Paint r21, float r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x38.b(android.graphics.Canvas, android.graphics.Paint, float):void");
    }
}

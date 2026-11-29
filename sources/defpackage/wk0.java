package defpackage;

import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;
public final class wk0 extends soa {
    public final Context r;
    public final int s;

    public wk0(Context context) {
        super(new ab3[1], new uk0[1]);
        this.r = context;
        this.s = -1;
    }

    @Override
    public final cb3 g() {
        return new uk0(this);
    }

    @Override
    public final String getName() {
        return "BitmapFactoryImageDecoder";
    }

    @Override
    public final ya3 i(ab3 ab3Var, cb3 cb3Var, boolean z) {
        boolean z2;
        uk0 uk0Var = (uk0) cb3Var;
        ByteBuffer byteBuffer = ab3Var.c;
        byteBuffer.getClass();
        kze.p(byteBuffer.hasArray());
        if (byteBuffer.arrayOffset() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        kze.f(z2);
        try {
            int i = this.s;
            if (i == -1) {
                Context context = this.r;
                if (context != null) {
                    Point y = ifc.y(context);
                    int i2 = y.x;
                    int i3 = y.y;
                    np4 np4Var = ab3Var.a;
                    if (np4Var != null) {
                        int i4 = np4Var.V;
                        if (i4 != -1) {
                            i2 *= i4;
                        }
                        int i5 = np4Var.W;
                        if (i5 != -1) {
                            i3 *= i5;
                        }
                    }
                    i = (Math.max(i2, i3) << 1) - 1;
                } else {
                    i = 4096;
                }
            }
            uk0Var.a = y00.f(byteBuffer.remaining(), i, byteBuffer.array());
            uk0Var.timeUs = ab3Var.e;
            return null;
        } catch (q08 e) {
            return new Exception("Could not decode image data with BitmapFactory.", e);
        } catch (IOException e2) {
            return new Exception(e2);
        }
    }
}

package defpackage;

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import java.util.NoSuchElementException;
import java.util.concurrent.ExecutorService;
import org.telegram.ui.LaunchActivity;
public final class wa5 implements za5, ya5, yz7, js5, g05, cp4, re, ov2 {
    public final byte a;

    public wa5(byte b) {
        this.a = b;
    }

    public static BlendMode f(Object obj) {
        return (BlendMode) obj;
    }

    public static void i() {
        throw new AssertionError();
    }

    public static void j(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static void l(String str, int i, Object obj, int i2) {
        throw new IndexOutOfBoundsException(str + i + obj + i2);
    }

    public static void o() {
        throw new NoSuchElementException();
    }

    public static void p(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    @Override
    public final String mo25a(bmd bmdVar) {
        long j = bmdVar.value;
        if (j > 0 && j <= 1500000000) {
            return null;
        }
        return "WALLET_STAKING_PREPARED_MISMATCH";
    }

    @Override
    public final void accept(Object obj) {
        ((ExecutorService) obj).shutdown();
    }

    @Override
    public final String b(int i) {
        switch (this.a) {
            case 4:
                return String.format("%02d", Integer.valueOf(i));
            default:
                return String.format("%02d", Integer.valueOf(i));
        }
    }

    @Override
    public final boolean d(int i, int i2, int i3, int i4, int i5) {
        switch (this.a) {
            case 6:
                return false;
            default:
                if (i != 2 ? !(i2 != 65 || i3 != 80 || i4 != 73 || i5 != 67) : !(i2 != 80 || i3 != 73 || i4 != 67)) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final Object k(Object obj) {
        Void r7 = (Void) obj;
        switch (this.a) {
            case 17:
                int M = nm.M(150.0f);
                Bitmap createBitmap = Bitmap.createBitmap(nm.M(200.0f), M, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.drawColor(yle.v0(null, yle.X5, false));
                Paint paint = new Paint(1);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                canvas.drawCircle(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f, M / 2.0f, paint);
                return createBitmap;
            case 18:
                Paint paint2 = new Paint(1);
                paint2.setColor(-14509328);
                int M2 = nm.M(150.0f);
                Bitmap createBitmap2 = Bitmap.createBitmap(M2, M2, Bitmap.Config.ARGB_8888);
                float f = M2 / 2.0f;
                new Canvas(createBitmap2).drawCircle(f, f, f, paint2);
                return createBitmap2;
            default:
                String str = LaunchActivity.I1;
                return new yq6();
        }
    }

    @Override
    public final boolean run() {
        String str = LaunchActivity.I1;
        if (apa.q.length() > 0 && !apa.y) {
            return true;
        }
        return false;
    }

    @Override
    public final void u(ze zeVar, int i) {
        switch (this.a) {
            case 24:
                zeVar.dismiss();
                return;
            default:
                zeVar.dismiss();
                return;
        }
    }

    @Override
    public final long a(bmd bmdVar) {
        return 0L;
    }
}

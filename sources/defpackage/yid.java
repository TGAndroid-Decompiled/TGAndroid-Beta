package defpackage;

import android.graphics.Bitmap;
import android.media.AudioRecordingConfiguration;
import java.io.InputStream;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
public final class yid implements um0, ljd, we {
    public final byte a;

    public yid(byte b) {
        this.a = b;
    }

    public static AudioRecordingConfiguration c(Object obj) {
        return (AudioRecordingConfiguration) obj;
    }

    public static void d(String str) {
        throw new UnsupportedOperationException(str);
    }

    @Override
    public final Object a(Bitmap bitmap) {
        int i = 0;
        switch (this.a) {
            case 0:
                if (bitmap != null && !bitmap.isRecycled()) {
                    int height = bitmap.getHeight();
                    i = Utilities.averageBitmapColor(bitmap, 0, (height * 9) / 10, bitmap.getWidth(), height);
                    break;
                }
                break;
            default:
                if (bitmap != null && !bitmap.isRecycled()) {
                    i = Utilities.averageBitmapColor(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight() / 10);
                    break;
                }
                break;
        }
        return Integer.valueOf(i);
    }

    @Override
    public final InputStream b() {
        return a.b.getResources().openRawResource(2131623998);
    }

    @Override
    public final void y(ef efVar, int i) {
        efVar.dismiss();
    }
}

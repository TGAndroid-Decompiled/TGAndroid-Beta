package defpackage;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
public final class y00 extends ContentObserver {
    public final ContentResolver a;
    public final Uri b;
    public final z00 c;

    public y00(z00 z00Var, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.c = z00Var;
        this.a = contentResolver;
        this.b = uri;
    }

    @Override
    public final void onChange(boolean z) {
        this.c.o();
    }
}

package defpackage;

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;
public final class x6d implements t6d {
    public final WallpapersListActivity a;

    public x6d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void b(File file, Bitmap bitmap, boolean z) {
        y0c y0cVar = new y0c(new c7d(file, file, ""), bitmap, false);
        y0cVar.i1(0L);
        this.a.presentFragment(y0cVar, z);
    }

    @Override
    public final void a() {
    }
}

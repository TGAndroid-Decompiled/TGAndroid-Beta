package defpackage;

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;
public final class z6d implements v6d {
    public final WallpapersListActivity a;

    public z6d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void b(File file, Bitmap bitmap, boolean z) {
        a1c a1cVar = new a1c(new e7d(file, file, ""), bitmap, false);
        a1cVar.i1(0L);
        this.a.presentFragment(a1cVar, z);
    }

    @Override
    public final void a() {
    }
}

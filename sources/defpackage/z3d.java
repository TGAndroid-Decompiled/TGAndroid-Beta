package defpackage;

import android.graphics.Bitmap;
import java.io.File;
import org.telegram.ui.WallpapersListActivity;
public final class z3d implements w3d {
    public final WallpapersListActivity a;

    public z3d(WallpapersListActivity wallpapersListActivity) {
        this.a = wallpapersListActivity;
    }

    @Override
    public final void b(File file, Bitmap bitmap, boolean z) {
        cyb cybVar = new cyb(new e4d(file, file, ""), bitmap, false);
        cybVar.h1(0L);
        this.a.presentFragment(cybVar, z);
    }

    @Override
    public final void a() {
    }
}

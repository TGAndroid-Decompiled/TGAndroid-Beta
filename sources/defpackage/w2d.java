package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;
public final class w2d extends s5d {
    public final byte E = 1;
    public final Object F;

    public w2d(j7d j7dVar, Context context, j6d j6dVar) {
        super(context, j6dVar, 0);
        this.F = j7dVar;
    }

    @Override
    public final void a() {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                x2d x2dVar = (x2d) obj;
                x2dVar.o = true;
                setPaused(true);
                setVisibility(8);
                x2dVar.a.invalidate();
                return;
            default:
                setPaused(true);
                setVisibility(8);
                ((j7d) obj).a.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.E) {
            case 1:
                ImageView imageView = ((j7d) this.F).a;
                super.onSurfaceTextureUpdated(surfaceTexture);
                if (this.n && imageView.getVisibility() == 0) {
                    imageView.setVisibility(4);
                    return;
                }
                return;
            default:
                super.onSurfaceTextureUpdated(surfaceTexture);
                return;
        }
    }

    public w2d(x2d x2dVar, Context context, t2d t2dVar) {
        super(context, t2dVar, 2);
        this.F = x2dVar;
    }
}

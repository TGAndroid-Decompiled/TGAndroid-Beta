package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;
public final class z9d extends ucd {
    public final byte H = 0;
    public final Object I;

    public z9d(led ledVar, Context context, m6d m6dVar) {
        super(context, m6dVar, 0);
        this.I = ledVar;
    }

    @Override
    public final void a() {
        byte b = this.H;
        Object obj = this.I;
        switch (b) {
            case 0:
                aad aadVar = (aad) obj;
                aadVar.o = true;
                setPaused(true);
                setVisibility(8);
                aadVar.a.invalidate();
                return;
            default:
                setPaused(true);
                setVisibility(8);
                ((led) obj).a.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.H) {
            case 1:
                ImageView imageView = ((led) this.I).a;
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

    public z9d(aad aadVar, Context context, w9d w9dVar) {
        super(context, w9dVar, 2);
        this.I = aadVar;
    }
}

package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;
public final class zpf extends vsf {
    public final byte H = 0;
    public final Object I;

    public zpf(nuf nufVar, Context context, zff zffVar) {
        super(context, zffVar, 0);
        this.I = nufVar;
    }

    @Override
    public final void a() {
        byte b = this.H;
        Object obj = this.I;
        switch (b) {
            case 0:
                aqf aqfVar = (aqf) obj;
                aqfVar.o = true;
                setPaused(true);
                setVisibility(8);
                aqfVar.a.invalidate();
                return;
            default:
                setPaused(true);
                setVisibility(8);
                ((nuf) obj).a.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.H) {
            case 1:
                ImageView imageView = ((nuf) this.I).a;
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

    public zpf(aqf aqfVar, Context context, wpf wpfVar) {
        super(context, wpfVar, 2);
        this.I = aqfVar;
    }
}

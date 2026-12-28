package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class z97 extends View {
    public final byte a = 0;
    public int b;
    public final Object c;
    public Object d;
    public final Object e;

    public z97(daa daaVar, Context context) {
        super(context);
        this.e = daaVar;
        this.c = new Paint(1);
        this.b = aje.u0(aje.b5, daaVar.K0);
        this.d = new LinearGradient(0.0f, 0.0f, 0.0f, nm.M(68.0f), new int[]{aje.q1(0.0f, this.b), this.b}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
    }

    public final void a() {
        av6 av6Var = (av6) this.e;
        int i = this.b;
        ArrayList arrayList = (ArrayList) this.c;
        if (arrayList.isEmpty() && getVisibility() != 8) {
            yv7.f(i).e.remove(av6Var);
            yv7.f(i).d(av6Var);
        } else if (!arrayList.isEmpty() && getVisibility() != 0) {
            yv7.f(i).e.remove(av6Var);
            setVisibility(0);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                if (!arrayList.isEmpty()) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((y97) arrayList.get(i)).a(canvas);
                    }
                    return;
                }
                return;
            default:
                Paint paint = (Paint) obj;
                int u0 = aje.u0(aje.b5, ((daa) this.e).K0);
                if (u0 != this.b) {
                    this.b = u0;
                    this.d = new LinearGradient(0.0f, 0.0f, 0.0f, nm.M(68.0f), new int[]{aje.q1(0.0f, u0), u0}, new float[]{0.0f, 0.2f}, Shader.TileMode.CLAMP);
                }
                paint.setShader((LinearGradient) this.d);
                canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                return;
        }
    }

    public z97(ViewGroup viewGroup, int i) {
        super(viewGroup.getContext());
        this.c = new ArrayList();
        this.e = new av6(this, (byte) 7);
        this.d = viewGroup;
        this.b = i;
    }
}

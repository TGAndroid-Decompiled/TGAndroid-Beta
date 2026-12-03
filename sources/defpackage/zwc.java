package defpackage;

import android.content.ClipboardManager;
import java.util.ArrayList;
import org.telegram.utils.twidget.z;
public final class zwc implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public zwc(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override
    public final void run() {
        CharSequence text;
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                axc axcVar = (axc) obj;
                ol.d3(new ihc(axcVar, i, axc.k(axcVar.R, i), (byte) 3));
                return;
            case 1:
                eyc eycVar = (eyc) obj;
                if (eycVar.r && !eycVar.y && i == eycVar.l0) {
                    eycVar.postDelayed(eycVar.m0, 500L);
                    return;
                }
                return;
            case 2:
                gzc gzcVar = (gzc) obj;
                ArrayList arrayList = gzcVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) gzcVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i2 = 0; i < arrayList.size() && i2 < split.length; i2++) {
                            ((k1d) arrayList.get(i)).setText(split[i2]);
                            i++;
                        }
                        gzcVar.d0();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 3:
                r0d r0dVar = (r0d) obj;
                if (!r0dVar.r && i == r0dVar.K) {
                    r0dVar.M = false;
                    r0dVar.a.g3.O(true);
                    return;
                }
                return;
            case 4:
                y4d y4dVar = (y4d) obj;
                llc llcVar = y4dVar.a;
                if (i == -1) {
                    if (llcVar.c0()) {
                        llcVar.f0();
                        y4dVar.n();
                    }
                    y4dVar.K = false;
                    return;
                } else if (i == 1) {
                    if (y4dVar.L) {
                        y4dVar.L = false;
                        llcVar.g0();
                        return;
                    }
                    return;
                } else if (i != -3 && i == -2 && llcVar.c0()) {
                    y4dVar.L = true;
                    llcVar.f0();
                    y4dVar.n();
                    return;
                } else {
                    return;
                }
            default:
                try {
                    ((z) obj).h(i);
                    return;
                } catch (Exception unused2) {
                    return;
                }
        }
    }
}

package org.telegram.utils.twidget;
public final class g implements h3d, g3d {
    public final Object a;

    public g(Object obj) {
        this.a = obj;
    }

    @Override
    public final void a(byte[] bArr) {
        WidgetEngineBackend.k((WidgetEngineBackend) this.a, bArr);
    }

    @Override
    public final void mo19run() {
        WidgetEngineBackend.m((h3d) this.a);
    }
}

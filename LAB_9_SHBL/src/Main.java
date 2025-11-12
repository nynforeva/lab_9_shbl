class AudioSystem {
    void power(boolean on) {
        System.out.println(on ? "Аудиосистема включена." : "Аудиосистема выключена.");
    }
    void volume(int v) {
        System.out.println("Громкость установлена на " + v);
    }
}

class VideoSystem {
    void power(boolean on) {
        System.out.println(on ? "Видеопроектор включён." : "Видеопроектор выключен.");
    }
    void resolution(String res) {
        System.out.println("Разрешение установлено: " + res);
    }
}

class LightSystem {
    void power(boolean on) {
        System.out.println(on ? "Освещение включено." : "Освещение выключено.");
    }
    void brightness(int b) {
        System.out.println("Яркость установлена на " + b);
    }
}

class HomeCinemaFacade {
    private AudioSystem audio;
    private VideoSystem video;
    private LightSystem light;

    HomeCinemaFacade(AudioSystem a, VideoSystem v, LightSystem l) {
        audio = a;
        video = v;
        light = l;
    }

    void startSession() {
        System.out.println(" Подготовка к просмотру фильма");
        light.power(true);
        light.brightness(5);
        audio.power(true);
        audio.volume(8);
        video.power(true);
        video.resolution("1080p");
        System.out.println("Фильм запущен!");
    }

    void stopSession() {
        System.out.println("Завершение сеанса");
        video.power(false);
        audio.power(false);
        light.power(false);
        System.out.println("Просмотр завершён.");
    }

public class Main {
    public static void main(String[] args) {
        AudioSystem audio = new AudioSystem();
        VideoSystem video = new VideoSystem();
        LightSystem light = new LightSystem();

        HomeCinemaFacade cinema = new HomeCinemaFacade(audio, video, light);

        cinema.startSession();
        System.out.println();
        cinema.stopSession();
    }
}

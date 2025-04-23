package wcl;

/* Этот скрипт сгенерирован Woowzsite для WCL */

/**
 * Класс содержащий в себе 4 данных типа long
 */
public class Vector4l {

	/* Данные */

	/** Первые данные */
	public long x;
	/** Вторые данные */
	public long y;
	/** Третьи данные */
	public long z;
	/** Четвёртые данные */
	public long w;

	/* Создание класса */

	/** Создаёт Vector4l */
	public Vector4l(){}
	/**
	 * Создаёт Vector4l с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector4l(float x){ Set(x) }
	/**
	 * Создаёт Vector4l с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector4l(float x, float y){ Set(x, y) }
	/**
	 * Создаёт Vector4l с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector4l(float x, float y, float z){ Set(x, y, z) }
	/**
	 * Создаёт Vector4l с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4l(float x, float y, float z, float w){ Set(x, y, z, w) }

	/**
	 * Создаёт Vector4l с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector4l(double x){ Set(x) }
	/**
	 * Создаёт Vector4l с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector4l(double x, double y){ Set(x, y) }
	/**
	 * Создаёт Vector4l с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector4l(double x, double y, double z){ Set(x, y, z) }
	/**
	 * Создаёт Vector4l с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4l(double x, double y, double z, double w){ Set(x, y, z, w) }

	/**
	 * Создаёт Vector4l с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector4l(int x){ Set(x) }
	/**
	 * Создаёт Vector4l с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector4l(int x, int y){ Set(x, y) }
	/**
	 * Создаёт Vector4l с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector4l(int x, int y, int z){ Set(x, y, z) }
	/**
	 * Создаёт Vector4l с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4l(int x, int y, int z, int w){ Set(x, y, z, w) }

	/**
	 * Создаёт Vector4l с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector4l(long x){ Set(x) }
	/**
	 * Создаёт Vector4l с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector4l(long x, long y){ Set(x, y) }
	/**
	 * Создаёт Vector4l с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector4l(long x, long y, long z){ Set(x, y, z) }
	/**
	 * Создаёт Vector4l с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4l(long x, long y, long z, long w){ Set(x, y, z, w) }

	/* Назначение данных */

	/**
	 * Устанавливает Vector4l все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4l Set(float v1){ this.x = (long)v1;this.y = (long)v1;this.z = (long)v1;this.w = (long)v1; return this; }
	/**
	 * Устанавливает Vector4l все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4l Set(float v1, float v2){ this.x = (long)v1; this.y = (long)v2;this.z = (long)v2;this.w = (long)v2; return this; }
	/**
	 * Устанавливает Vector4l все {@code 3} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4l Set(float v1, float v2, float v3){ this.x = (long)v1; this.y = (long)v2; this.z = (long)v3;this.w = (long)v3; return this; }
	/**
	 * Устанавливает Vector4l все {@code 4} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные 
	 * @param v4 Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4l Set(float v1, float v2, float v3, float v4){ this.x = (long)v1; this.y = (long)v2; this.z = (long)v3; this.w = (long)v4; return this; }

	/**
	 * Устанавливает Vector4l все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4l Set(double v1){ this.x = (long)v1;this.y = (long)v1;this.z = (long)v1;this.w = (long)v1; return this; }
	/**
	 * Устанавливает Vector4l все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4l Set(double v1, double v2){ this.x = (long)v1; this.y = (long)v2;this.z = (long)v2;this.w = (long)v2; return this; }
	/**
	 * Устанавливает Vector4l все {@code 3} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4l Set(double v1, double v2, double v3){ this.x = (long)v1; this.y = (long)v2; this.z = (long)v3;this.w = (long)v3; return this; }
	/**
	 * Устанавливает Vector4l все {@code 4} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные 
	 * @param v4 Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4l Set(double v1, double v2, double v3, double v4){ this.x = (long)v1; this.y = (long)v2; this.z = (long)v3; this.w = (long)v4; return this; }

	/**
	 * Устанавливает Vector4l все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4l Set(int v1){ this.x = (long)v1;this.y = (long)v1;this.z = (long)v1;this.w = (long)v1; return this; }
	/**
	 * Устанавливает Vector4l все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4l Set(int v1, int v2){ this.x = (long)v1; this.y = (long)v2;this.z = (long)v2;this.w = (long)v2; return this; }
	/**
	 * Устанавливает Vector4l все {@code 3} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4l Set(int v1, int v2, int v3){ this.x = (long)v1; this.y = (long)v2; this.z = (long)v3;this.w = (long)v3; return this; }
	/**
	 * Устанавливает Vector4l все {@code 4} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные 
	 * @param v4 Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4l Set(int v1, int v2, int v3, int v4){ this.x = (long)v1; this.y = (long)v2; this.z = (long)v3; this.w = (long)v4; return this; }

	/**
	 * Устанавливает Vector4l все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4l Set(long v1){ this.x = v1;this.y = v1;this.z = v1;this.w = v1; return this; }
	/**
	 * Устанавливает Vector4l все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4l Set(long v1, long v2){ this.x = v1; this.y = v2;this.z = v2;this.w = v2; return this; }
	/**
	 * Устанавливает Vector4l все {@code 3} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4l Set(long v1, long v2, long v3){ this.x = v1; this.y = v2; this.z = v3;this.w = v3; return this; }
	/**
	 * Устанавливает Vector4l все {@code 4} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные 
	 * @param v4 Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4l Set(long v1, long v2, long v3, long v4){ this.x = v1; this.y = v2; this.z = v3; this.w = v4; return this; }

		/**
		 * Копирует данные из Vector2f в Vector4l
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4l Set(Vector2f v){ Set((long)v.x, (long)v.y, (long)v.y, (long)v.y); return this; }
		/**
		 * Копирует данные из Vector3f в Vector4l
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4l Set(Vector3f v){ Set((long)v.x, (long)v.y, (long)v.z, (long)v.z); return this; }
		/**
		 * Копирует данные из Vector4f в Vector4l
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4l Set(Vector4f v){ Set((long)v.x, (long)v.y, (long)v.z, (long)v.w); return this; }
		/**
		 * Копирует данные из Vector2d в Vector4l
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4l Set(Vector2d v){ Set((long)v.x, (long)v.y, (long)v.y, (long)v.y); return this; }
		/**
		 * Копирует данные из Vector3d в Vector4l
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4l Set(Vector3d v){ Set((long)v.x, (long)v.y, (long)v.z, (long)v.z); return this; }
		/**
		 * Копирует данные из Vector4d в Vector4l
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4l Set(Vector4d v){ Set((long)v.x, (long)v.y, (long)v.z, (long)v.w); return this; }
		/**
		 * Копирует данные из Vector2i в Vector4l
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4l Set(Vector2i v){ Set((long)v.x, (long)v.y, (long)v.y, (long)v.y); return this; }
		/**
		 * Копирует данные из Vector3i в Vector4l
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4l Set(Vector3i v){ Set((long)v.x, (long)v.y, (long)v.z, (long)v.z); return this; }
		/**
		 * Копирует данные из Vector4i в Vector4l
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4l Set(Vector4i v){ Set((long)v.x, (long)v.y, (long)v.z, (long)v.w); return this; }
		/**
		 * Копирует данные из Vector2l в Vector4l
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4l Set(Vector2l v){ Set(v.x, v.y, v.y, v.y); return this; }
		/**
		 * Копирует данные из Vector3l в Vector4l
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4l Set(Vector3l v){ Set(v.x, v.y, v.z, v.z); return this; }
		/**
		 * Копирует данные из Vector4l в Vector4l
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4l Set(Vector4l v){ Set(v.x, v.y, v.z, v.w); return this; }
}
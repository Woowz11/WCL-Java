package wcl;

/* Этот скрипт сгенерирован Woowzsite для WCL */

/**
 * Класс содержащий в себе 2 данных типа long
 */
public class Vector2l {

	/* Данные */

	/** Первые данные */
	public long x;
	/** Вторые данные */
	public long y;

	/* Создание класса */

	/** Создаёт Vector2l */
	public Vector2l(){}
	/**
	 * Создаёт Vector2l с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector2l(float x){ Set(x) }
	/**
	 * Создаёт Vector2l с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2l(float x, float y){ Set(x, y) }

	/**
	 * Создаёт Vector2l с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector2l(double x){ Set(x) }
	/**
	 * Создаёт Vector2l с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2l(double x, double y){ Set(x, y) }

	/**
	 * Создаёт Vector2l с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector2l(int x){ Set(x) }
	/**
	 * Создаёт Vector2l с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2l(int x, int y){ Set(x, y) }

	/**
	 * Создаёт Vector2l с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector2l(long x){ Set(x) }
	/**
	 * Создаёт Vector2l с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2l(long x, long y){ Set(x, y) }

	/* Назначение данных */

	/**
	 * Устанавливает Vector2l все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector2l Set(float v1){ this.x = (long)v1;this.y = (long)v1; return this; }
	/**
	 * Устанавливает Vector2l все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @return Результат
 	 */
	public Vector2l Set(float v1, float v2){ this.x = (long)v1; this.y = (long)v2; return this; }

	/**
	 * Устанавливает Vector2l все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector2l Set(double v1){ this.x = (long)v1;this.y = (long)v1; return this; }
	/**
	 * Устанавливает Vector2l все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @return Результат
 	 */
	public Vector2l Set(double v1, double v2){ this.x = (long)v1; this.y = (long)v2; return this; }

	/**
	 * Устанавливает Vector2l все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector2l Set(int v1){ this.x = (long)v1;this.y = (long)v1; return this; }
	/**
	 * Устанавливает Vector2l все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @return Результат
 	 */
	public Vector2l Set(int v1, int v2){ this.x = (long)v1; this.y = (long)v2; return this; }

	/**
	 * Устанавливает Vector2l все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector2l Set(long v1){ this.x = v1;this.y = v1; return this; }
	/**
	 * Устанавливает Vector2l все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @return Результат
 	 */
	public Vector2l Set(long v1, long v2){ this.x = v1; this.y = v2; return this; }

		/**
		 * Копирует данные из Vector2f в Vector2l
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2l Set(Vector2f v){ Set((long)v.x, (long)v.y); return this; }
		/**
		 * Копирует данные из Vector3f в Vector2l
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2l Set(Vector3f v){ Set((long)v.x, (long)v.y); return this; }
		/**
		 * Копирует данные из Vector4f в Vector2l
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2l Set(Vector4f v){ Set((long)v.x, (long)v.y); return this; }
		/**
		 * Копирует данные из Vector2d в Vector2l
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2l Set(Vector2d v){ Set((long)v.x, (long)v.y); return this; }
		/**
		 * Копирует данные из Vector3d в Vector2l
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2l Set(Vector3d v){ Set((long)v.x, (long)v.y); return this; }
		/**
		 * Копирует данные из Vector4d в Vector2l
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2l Set(Vector4d v){ Set((long)v.x, (long)v.y); return this; }
		/**
		 * Копирует данные из Vector2i в Vector2l
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2l Set(Vector2i v){ Set((long)v.x, (long)v.y); return this; }
		/**
		 * Копирует данные из Vector3i в Vector2l
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2l Set(Vector3i v){ Set((long)v.x, (long)v.y); return this; }
		/**
		 * Копирует данные из Vector4i в Vector2l
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2l Set(Vector4i v){ Set((long)v.x, (long)v.y); return this; }
		/**
		 * Копирует данные из Vector2l в Vector2l
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2l Set(Vector2l v){ Set(v.x, v.y); return this; }
		/**
		 * Копирует данные из Vector3l в Vector2l
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2l Set(Vector3l v){ Set(v.x, v.y); return this; }
		/**
		 * Копирует данные из Vector4l в Vector2l
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2l Set(Vector4l v){ Set(v.x, v.y); return this; }
}
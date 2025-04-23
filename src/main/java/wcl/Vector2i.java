package wcl;

/* Этот скрипт сгенерирован Woowzsite для WCL */

/**
 * Класс содержащий в себе 2 данных типа int
 */
public class Vector2i {

	/* Данные */

	/** Первые данные */
	public int x;
	/** Вторые данные */
	public int y;

	/* Создание класса */

	/** Создаёт Vector2i */
	public Vector2i(){}
	/**
	 * Создаёт Vector2i с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector2i(float x){ Set(x) }
	/**
	 * Создаёт Vector2i с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2i(float x, float y){ Set(x, y) }

	/**
	 * Создаёт Vector2i с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector2i(double x){ Set(x) }
	/**
	 * Создаёт Vector2i с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2i(double x, double y){ Set(x, y) }

	/**
	 * Создаёт Vector2i с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector2i(int x){ Set(x) }
	/**
	 * Создаёт Vector2i с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2i(int x, int y){ Set(x, y) }

	/**
	 * Создаёт Vector2i с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector2i(long x){ Set(x) }
	/**
	 * Создаёт Vector2i с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2i(long x, long y){ Set(x, y) }

	/* Назначение данных */

	/**
	 * Устанавливает Vector2i все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector2i Set(float v1){ this.x = (int)v1;this.y = (int)v1; return this; }
	/**
	 * Устанавливает Vector2i все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @return Результат
 	 */
	public Vector2i Set(float v1, float v2){ this.x = (int)v1; this.y = (int)v2; return this; }

	/**
	 * Устанавливает Vector2i все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector2i Set(double v1){ this.x = (int)v1;this.y = (int)v1; return this; }
	/**
	 * Устанавливает Vector2i все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @return Результат
 	 */
	public Vector2i Set(double v1, double v2){ this.x = (int)v1; this.y = (int)v2; return this; }

	/**
	 * Устанавливает Vector2i все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector2i Set(int v1){ this.x = v1;this.y = v1; return this; }
	/**
	 * Устанавливает Vector2i все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @return Результат
 	 */
	public Vector2i Set(int v1, int v2){ this.x = v1; this.y = v2; return this; }

	/**
	 * Устанавливает Vector2i все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector2i Set(long v1){ this.x = (int)v1;this.y = (int)v1; return this; }
	/**
	 * Устанавливает Vector2i все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @return Результат
 	 */
	public Vector2i Set(long v1, long v2){ this.x = (int)v1; this.y = (int)v2; return this; }

		/**
		 * Копирует данные из Vector2f в Vector2i
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2i Set(Vector2f v){ Set((int)v.x, (int)v.y); return this; }
		/**
		 * Копирует данные из Vector3f в Vector2i
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2i Set(Vector3f v){ Set((int)v.x, (int)v.y); return this; }
		/**
		 * Копирует данные из Vector4f в Vector2i
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2i Set(Vector4f v){ Set((int)v.x, (int)v.y); return this; }
		/**
		 * Копирует данные из Vector2d в Vector2i
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2i Set(Vector2d v){ Set((int)v.x, (int)v.y); return this; }
		/**
		 * Копирует данные из Vector3d в Vector2i
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2i Set(Vector3d v){ Set((int)v.x, (int)v.y); return this; }
		/**
		 * Копирует данные из Vector4d в Vector2i
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2i Set(Vector4d v){ Set((int)v.x, (int)v.y); return this; }
		/**
		 * Копирует данные из Vector2i в Vector2i
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2i Set(Vector2i v){ Set(v.x, v.y); return this; }
		/**
		 * Копирует данные из Vector3i в Vector2i
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2i Set(Vector3i v){ Set(v.x, v.y); return this; }
		/**
		 * Копирует данные из Vector4i в Vector2i
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2i Set(Vector4i v){ Set(v.x, v.y); return this; }
		/**
		 * Копирует данные из Vector2l в Vector2i
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2i Set(Vector2l v){ Set((int)v.x, (int)v.y); return this; }
		/**
		 * Копирует данные из Vector3l в Vector2i
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2i Set(Vector3l v){ Set((int)v.x, (int)v.y); return this; }
		/**
		 * Копирует данные из Vector4l в Vector2i
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2i Set(Vector4l v){ Set((int)v.x, (int)v.y); return this; }
}